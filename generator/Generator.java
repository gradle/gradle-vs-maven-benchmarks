import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Generates the synthetic benchmark projects: one model, two builds (Gradle Kotlin DSL and Maven) side by side,
 * plus the gradle-profiler scenario file for each shape.
 *
 * <p>Dependency-free, Java 21, single file. Run from the repository root:
 * <pre>java generator/Generator.java [--seed N] [--out DIR] [--scenarios DIR] [--template DIR] [--counts CSV] (all | shape...)</pre>
 *
 * <p>Deterministic: the only randomness is {@link java.util.Random} seeded from --seed and the shape name, all
 * collections are ordered, and nothing depends on time, locale or the file system. Same input, same bytes.
 */
public class Generator {

    // ---------------------------------------------------------------------------------------------------------
    // Pinned versions (Maven Central, checked 2026-12-07). JUnit stays on 5.x as PLAN.md says "JUnit 5".
    // ---------------------------------------------------------------------------------------------------------
    static final String GRADLE_VERSION = "9.9.3";
    static final Map<String, String> LIB_VERSIONS = linkedMap(
            "junit", "5.14.5",
            "assertj", "3.27.7",
            "jackson", "2.23.0",
            "guava", "33.8.0-jre",
            "slf4j", "2.0.20",
            "mapstruct", "1.6.3");
    static final Map<String, String> MAVEN_PLUGINS = linkedMap(
            "maven-clean-plugin", "3.5.0",
            "maven-resources-plugin", "3.5.0",
            "maven-compiler-plugin", "3.16.0",
            "maven-surefire-plugin", "3.6.1",
            "maven-jar-plugin", "3.5.1",
            "maven-install-plugin", "3.2.0",
            "maven-deploy-plugin", "3.2.0",
            "maven-site-plugin", "3.22.0");
    static final String GROUP = "org.example.bench";
    static final String VERSION = "1.0.0-SNAPSHOT";
    static final String HEAP = "-Xmx2g";

    // ---------------------------------------------------------------------------------------------------------
    // Shapes (PLAN.md "B. Generated projects"). layers = units per layer, bottom (core) to top (apps).
    // The monolith is one physical module; its units are packages inside it, layered the same way.
    // ---------------------------------------------------------------------------------------------------------
    record Shape(String name, int[] layers, int mainFiles, boolean monolith) {
        int units() { return Arrays.stream(layers).sum(); }
    }

    static final List<Shape> SHAPES = List.of(
            new Shape("service", new int[] {3, 3, 2}, 800, false),
            new Shape("medium", new int[] {6, 9, 12, 13, 12, 8}, 8_000, false),
            new Shape("large", new int[] {16, 32, 48, 64, 72, 72, 56, 40}, 50_000, false),
            new Shape("monolith", new int[] {4, 8, 12, 10, 6}, 10_000, true));

    // Model knobs.
    static final double SIZE_SKEW = 0.7;        // file count of the unit with size rank r is proportional to r^-0.7
    static final int MIN_FILES = 5;             // Facade, Rec2, Service3, Mapper4, Json5 fit in every unit
    static final double API_EDGE_SHARE = 0.35;  // share of unit-to-unit edges whose types appear in the public API
    static final double PROCESSOR_SHARE = 0.25; // share of units that use MapStruct
    static final double JACKSON_SHARE = 0.30;   // share of units that use Jackson

    enum Kind { FACADE, RECORD, SERVICE, SHAPE, ENUM, JSON, MAPPER }

    enum Algo { PRIME_COUNT, COLLATZ_STEPS, FIB_MOD, FACTORIAL_DIGIT_SUM, GCD_SUM, DIGIT_REVERSE_SUM }

    static final class Dep {
        final Unit target;
        final boolean api;
        Dep(Unit target, boolean api) { this.target = target; this.api = api; }
    }

    static final class FileSpec {
        final Kind kind;
        final int index;
        int recordRef;          // index of a record in the same unit used by this file
        Algo algo1, algo2;      // services only
        long[][] rows1, rows2;  // test rows (input, expected) computed here, asserted by the generated tests
        Dep upstream;           // services only: the dependency facade a service mixes in
        FileSpec(Kind kind, int index) { this.kind = kind; this.index = index; }
    }

    static final class Unit {
        final int layer, indexInLayer;
        final String role, name, pkg, prefix;
        int mainFiles;
        final List<Dep> deps = new ArrayList<>();
        final List<Unit> dependents = new ArrayList<>();
        boolean mapstruct, jackson;
        final List<FileSpec> files = new ArrayList<>();
        final long salt;

        Unit(int layer, int indexInLayer, String role, long salt) {
            this.layer = layer;
            this.indexInLayer = indexInLayer;
            this.role = role;
            String idx = String.format(Locale.ROOT, "%03d", indexInLayer + 1);
            this.name = role + layer + "-" + idx;
            this.pkg = GROUP + "." + role + layer + ".m" + idx;
            this.prefix = Character.toUpperCase(role.charAt(0)) + role.substring(1) + layer + "M" + idx;
            this.salt = salt;
        }

        boolean core() { return layer == 0; }
        boolean slf4j() { return layer > 0; }
        String facade() { return prefix + "Facade"; }
        String cls(FileSpec f) {
            return switch (f.kind) {
                case FACADE -> facade();
                case RECORD -> prefix + "Rec" + f.index;
                case SERVICE -> prefix + "Service" + f.index;
                case SHAPE -> prefix + "Shape" + f.index;
                case ENUM -> prefix + "Kind" + f.index;
                case JSON -> prefix + "Json" + f.index;
                case MAPPER -> prefix + "Mapper" + f.index;
            };
        }
        String pkgPath() { return pkg.replace('.', '/'); }
    }

    static final class Model {
        final Shape shape;
        final List<Unit> units = new ArrayList<>();
        Unit coreTarget, leafTarget;
        FileSpec leafTargetFile;
        Model(Shape shape) { this.shape = shape; }
    }

    // ---------------------------------------------------------------------------------------------------------
    // Model construction
    // ---------------------------------------------------------------------------------------------------------
    static String role(int layer, int layers) {
        if (layer == 0) return "core";
        if (layer == layers - 1) return "app";
        return layer <= (layers - 1) / 2.0 ? "domain" : "service";
    }

    static Model build(Shape shape, long seed) {
        Random rnd = new Random(seed ^ shape.name().hashCode());
        Model m = new Model(shape);
        int depth = shape.layers().length;
        List<List<Unit>> byLayer = new ArrayList<>();
        for (int l = 0; l < depth; l++) {
            List<Unit> layer = new ArrayList<>();
            for (int i = 0; i < shape.layers()[l]; i++) {
                Unit u = new Unit(l, i, role(l, depth), 1 + rnd.nextInt(1_000_000));
                layer.add(u);
                m.units.add(u);
            }
            byLayer.add(layer);
        }

        // Dependencies: 2-5 per unit above layer 0, at least one in the layer directly below (so the graph has the
        // stated depth), the rest from any lower layer, favouring nearby layers and "popular" units (a few shared
        // modules that many others use, as in real repos).
        for (int l = 1; l < depth; l++) {
            List<Unit> lower = new ArrayList<>();
            for (int k = 0; k < l; k++) lower.addAll(byLayer.get(k));
            for (Unit u : byLayer.get(l)) {
                int want = Math.min(2 + rnd.nextInt(4), lower.size());
                List<Unit> chosen = new ArrayList<>();
                chosen.add(pickWeighted(byLayer.get(l - 1), x -> popularity(x), rnd));
                while (chosen.size() < want) {
                    final int layer = l;
                    Unit c = pickWeighted(lower, x -> popularity(x) / (layer - x.layer), rnd);
                    if (!chosen.contains(c)) chosen.add(c);
                }
                for (Unit c : chosen) {
                    u.deps.add(new Dep(c, rnd.nextDouble() < API_EDGE_SHARE));
                    c.dependents.add(u);
                }
            }
        }

        // Uneven sizes: Zipf-like weights by size rank, ranks shuffled over units.
        int n = m.units.size();
        List<Integer> ranks = new ArrayList<>();
        for (int r = 1; r <= n; r++) ranks.add(r);
        Collections.shuffle(ranks, rnd);
        double[] w = new double[n];
        double total = 0;
        for (int i = 0; i < n; i++) { w[i] = Math.pow(ranks.get(i), -SIZE_SKEW); total += w[i]; }
        int remaining = shape.mainFiles() - n * MIN_FILES;
        int[] alloc = new int[n];
        double[] frac = new double[n];
        int used = 0;
        for (int i = 0; i < n; i++) {
            double exact = remaining * w[i] / total;
            alloc[i] = (int) Math.floor(exact);
            frac[i] = exact - alloc[i];
            used += alloc[i];
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, Comparator.<Integer>comparingDouble(i -> -frac[i]).thenComparingInt(i -> i));
        for (int k = 0; k < remaining - used; k++) alloc[order[k]]++;
        for (int i = 0; i < n; i++) m.units.get(i).mainFiles = MIN_FILES + alloc[i];

        // Feature flags: exactly round(share * n) units, chosen at random.
        for (Unit u : sample(m.units, (int) Math.round(PROCESSOR_SHARE * n), rnd)) u.mapstruct = true;
        for (Unit u : sample(m.units, (int) Math.round(JACKSON_SHARE * n), rnd)) u.jackson = true;

        // Files.
        for (Unit u : m.units) planFiles(u, rnd);

        // Mutation targets.
        // S5/S6 (PLAN.md decision 16): the facade of the core unit with the most transitive dependents (ties: most
        // direct dependents, then name). S4/S7: a service (and its test) in the median-sized leaf unit (no dependents).
        m.coreTarget = byLayer.get(0).stream()
                .max(Comparator.<Unit>comparingInt(u -> transitiveDependents(u))
                        .thenComparingInt(u -> u.dependents.size())
                        .thenComparing(u -> u.name, Comparator.reverseOrder()))
                .orElseThrow();
        List<Unit> leaves = m.units.stream().filter(u -> u.dependents.isEmpty() && u.layer > 0)
                .sorted(Comparator.<Unit>comparingInt(u -> u.mainFiles).thenComparing(u -> u.name))
                .collect(Collectors.toList());
        if (leaves.isEmpty()) throw new IllegalStateException("no leaf unit");
        m.leafTarget = leaves.get(leaves.size() / 2);
        m.leafTargetFile = m.leafTarget.files.stream().filter(f -> f.kind == Kind.SERVICE).findFirst().orElseThrow();
        return m;
    }

    static double popularity(Unit u) { return 1.0 / Math.pow(1 + u.indexInLayer, 0.7); }

    static int transitiveDependents(Unit u) {
        java.util.Set<Unit> seen = new java.util.LinkedHashSet<>();
        List<Unit> todo = new ArrayList<>(u.dependents);
        while (!todo.isEmpty()) {
            Unit x = todo.remove(todo.size() - 1);
            if (seen.add(x)) todo.addAll(x.dependents);
        }
        return seen.size();
    }

    interface Weight { double of(Unit u); }

    static Unit pickWeighted(List<Unit> from, Weight weight, Random rnd) {
        double sum = 0;
        for (Unit u : from) sum += weight.of(u);
        double x = rnd.nextDouble() * sum;
        for (Unit u : from) { x -= weight.of(u); if (x < 0) return u; }
        return from.get(from.size() - 1);
    }

    static List<Unit> sample(List<Unit> from, int count, Random rnd) {
        List<Unit> copy = new ArrayList<>(from);
        Collections.shuffle(copy, rnd);
        return copy.subList(0, count);
    }

    static void planFiles(Unit u, Random rnd) {
        List<Integer> records = new ArrayList<>();
        for (int i = 1; i <= u.mainFiles; i++) {
            Kind k;
            if (i == 1) k = Kind.FACADE;
            else if (i == 2) k = Kind.RECORD;
            else if (i == 3) k = Kind.SERVICE;
            else if (i == 4 && u.mapstruct) k = Kind.MAPPER;
            else if (i == 5 && u.jackson) k = Kind.JSON;
            else {
                int roll = rnd.nextInt(100);
                if (roll < 30) k = Kind.RECORD;
                else if (roll < 45) k = Kind.SHAPE;
                else if (roll < 80) k = Kind.SERVICE;
                else if (roll < 88) k = Kind.ENUM;
                else if (roll < 94) k = u.jackson ? Kind.JSON : Kind.SERVICE;
                else k = u.mapstruct ? Kind.MAPPER : Kind.RECORD;
            }
            FileSpec f = new FileSpec(k, i);
            f.recordRef = k == Kind.RECORD ? i : k == Kind.FACADE ? 2 : records.get(rnd.nextInt(records.size()));
            if (k == Kind.RECORD) records.add(i);
            if (k == Kind.SERVICE) {
                Algo[] all = Algo.values();
                f.algo1 = all[rnd.nextInt(all.length)];
                do { f.algo2 = all[rnd.nextInt(all.length)]; } while (f.algo2 == f.algo1);
                f.rows1 = rows(f.algo1, rnd);
                f.rows2 = rows(f.algo2, rnd);
                if (!u.deps.isEmpty()) f.upstream = u.deps.get(rnd.nextInt(u.deps.size()));
            }
            u.files.add(f);
        }
    }

    // ---------------------------------------------------------------------------------------------------------
    // The small computations the generated services perform. The generator computes the expected values with the
    // same algorithms; the generated tests assert them.
    // ---------------------------------------------------------------------------------------------------------
    static long[][] rows(Algo a, Random rnd) {
        long[][] rows = new long[3][];
        for (int i = 0; i < 3; i++) {
            int input = switch (a) {
                case PRIME_COUNT -> 1_000 + rnd.nextInt(99_000);
                case COLLATZ_STEPS -> 1 + rnd.nextInt(1_000_000);
                case FIB_MOD -> 10 + rnd.nextInt(99_990);
                case FACTORIAL_DIGIT_SUM -> 10 + rnd.nextInt(390);
                case GCD_SUM -> 100 + rnd.nextInt(49_900);
                case DIGIT_REVERSE_SUM -> 100 + rnd.nextInt(49_900);
            };
            rows[i] = new long[] {input, compute(a, input)};
        }
        return rows;
    }

    static long compute(Algo a, int n) {
        switch (a) {
            case PRIME_COUNT: {
                boolean[] composite = new boolean[n + 1];
                long count = 0;
                for (int i = 2; i <= n; i++) {
                    if (!composite[i]) {
                        count++;
                        for (long j = (long) i * i; j <= n; j += i) composite[(int) j] = true;
                    }
                }
                return count;
            }
            case COLLATZ_STEPS: {
                long x = n, steps = 0;
                while (x != 1) { x = (x % 2 == 0) ? x / 2 : 3 * x + 1; steps++; }
                return steps;
            }
            case FIB_MOD: {
                long p = 0, q = 1;
                for (int i = 0; i < n; i++) { long t = (p + q) % 1_000_000_007L; p = q; q = t; }
                return p;
            }
            case FACTORIAL_DIGIT_SUM: {
                BigInteger f = BigInteger.ONE;
                for (int i = 2; i <= n; i++) f = f.multiply(BigInteger.valueOf(i));
                long s = 0;
                for (char c : f.toString().toCharArray()) s += c - '0';
                return s;
            }
            case GCD_SUM: {
                long s = 0;
                for (int i = 1; i <= n; i++) { int p = i, q = n; while (q != 0) { int t = p % q; p = q; q = t; } s += p; }
                return s;
            }
            case DIGIT_REVERSE_SUM: {
                long s = 0;
                for (int i = 1; i <= n; i++) { int x = i, r = 0; while (x > 0) { r = r * 10 + x % 10; x /= 10; } s += r; }
                return s;
            }
        }
        throw new IllegalArgumentException(a.toString());
    }

    static String algoMethod(Algo a) {
        return switch (a) {
            case PRIME_COUNT -> "primeCount";
            case COLLATZ_STEPS -> "collatzSteps";
            case FIB_MOD -> "fibMod";
            case FACTORIAL_DIGIT_SUM -> "factorialDigitSum";
            case GCD_SUM -> "gcdSum";
            case DIGIT_REVERSE_SUM -> "digitReverseSum";
        };
    }

    /** Same algorithms as {@link #compute}, emitted as Java source in plain syntax. */
    static String algoSource(Algo a) {
        String name = algoMethod(a);
        String body = switch (a) {
            case PRIME_COUNT -> """
                    boolean[] composite = new boolean[n + 1];
                    long count = 0;
                    for (int i = 2; i <= n; i++) {
                        if (!composite[i]) {
                            count++;
                            for (long j = (long) i * i; j <= n; j += i) {
                                composite[(int) j] = true;
                            }
                        }
                    }
                    return count;
                    """;
            case COLLATZ_STEPS -> """
                    long x = n;
                    long steps = 0;
                    while (x != 1) {
                        x = (x % 2 == 0) ? x / 2 : 3 * x + 1;
                        steps++;
                    }
                    return steps;
                    """;
            case FIB_MOD -> """
                    long p = 0;
                    long q = 1;
                    for (int i = 0; i < n; i++) {
                        long t = (p + q) % 1_000_000_007L;
                        p = q;
                        q = t;
                    }
                    return p;
                    """;
            case FACTORIAL_DIGIT_SUM -> """
                    BigInteger f = BigInteger.ONE;
                    for (int i = 2; i <= n; i++) {
                        f = f.multiply(BigInteger.valueOf(i));
                    }
                    long s = 0;
                    for (char c : f.toString().toCharArray()) {
                        s += c - '0';
                    }
                    return s;
                    """;
            case GCD_SUM -> """
                    long s = 0;
                    for (int i = 1; i <= n; i++) {
                        int p = i;
                        int q = n;
                        while (q != 0) {
                            int t = p % q;
                            p = q;
                            q = t;
                        }
                        s += p;
                    }
                    return s;
                    """;
            case DIGIT_REVERSE_SUM -> """
                    long s = 0;
                    for (int i = 1; i <= n; i++) {
                        int x = i;
                        int r = 0;
                        while (x > 0) {
                            r = r * 10 + x % 10;
                            x /= 10;
                        }
                        s += r;
                    }
                    return s;
                    """;
        };
        return "    public long " + name + "(int n) {\n" + indent(body, 8) + "    }\n";
    }

    // ---------------------------------------------------------------------------------------------------------
    // Java sources
    // ---------------------------------------------------------------------------------------------------------
    static String javaFile(Unit u, FileSpec f) {
        return switch (f.kind) {
            case FACADE -> facade(u);
            case RECORD -> record(u, f);
            case SERVICE -> service(u, f);
            case SHAPE -> shape(u, f);
            case ENUM -> enumType(u, f);
            case JSON -> json(u, f);
            case MAPPER -> mapper(u, f);
        };
    }

    static String javaTest(Unit u, FileSpec f) {
        return switch (f.kind) {
            case FACADE -> facadeTest(u);
            case RECORD -> recordTest(u, f);
            case SERVICE -> serviceTest(u, f);
            case SHAPE -> shapeTest(u, f);
            case ENUM -> enumTest(u, f);
            case JSON -> jsonTest(u, f);
            case MAPPER -> mapperTest(u, f);
        };
    }

    static String rec(Unit u, int index) { return u.prefix + "Rec" + index; }

    static String header(Unit u, List<String> imports) {
        StringBuilder sb = new StringBuilder("package " + u.pkg + ";\n\n");
        List<String> statics = imports.stream().filter(s -> s.startsWith("static ")).sorted().toList();
        List<String> normal = imports.stream().filter(s -> !s.startsWith("static ")).distinct().sorted().toList();
        for (String s : statics) sb.append("import ").append(s).append(";\n");
        if (!statics.isEmpty()) sb.append("\n");
        for (String s : normal) sb.append("import ").append(s).append(";\n");
        if (!normal.isEmpty()) sb.append("\n");
        return sb.toString();
    }

    /**
     * The module's entry point, referenced by every dependent unit. Classic syntax only: gradle-profiler's
     * JavaParser-based mutators rewrite this file in S5/S6, and the first method (describe) is where they insert
     * their change.
     */
    static String facade(Unit u) {
        List<String> imports = new ArrayList<>();
        for (Dep d : u.deps) {
            if (!d.target.pkg.equals(u.pkg)) imports.add(d.target.pkg + "." + d.target.facade());
            if (d.api && !d.target.pkg.equals(u.pkg)) imports.add(d.target.pkg + "." + rec(d.target, 2));
        }
        if (u.core()) {
            imports.add("com.google.common.collect.ImmutableList");
        }
        StringBuilder sb = new StringBuilder(header(u, imports));
        sb.append("/**\n * Entry point of unit {@code ").append(u.name).append("}. Dependent units reference this class.\n */\n");
        sb.append("public class ").append(u.facade()).append(" {\n");
        sb.append("    private static final ").append(u.facade()).append(" INSTANCE = new ").append(u.facade()).append("();\n\n");
        for (int i = 0; i < u.deps.size(); i++) {
            Dep d = u.deps.get(i);
            sb.append("    private final ").append(d.target.facade()).append(" upstream").append(i)
                    .append(" = ").append(d.target.facade()).append(".instance();\n");
        }
        if (!u.deps.isEmpty()) sb.append("\n");
        sb.append("    public String describe() {\n");
        sb.append("        return \"").append(u.name).append(" facade\";\n");
        sb.append("    }\n\n");
        sb.append("    public static ").append(u.facade()).append(" instance() {\n");
        sb.append("        return INSTANCE;\n");
        sb.append("    }\n\n");
        sb.append("    public long mix(long x) {\n");
        sb.append("        long h = x * 0x9E3779B97F4A7C15L + ").append(u.salt).append("L;\n");
        sb.append("        h ^= h >>> 29;\n");
        if (u.deps.isEmpty()) sb.append("        return h;\n");
        else sb.append("        return h + upstream0.mix(x & 0xFF);\n");
        sb.append("    }\n\n");
        sb.append("    public int size() {\n");
        sb.append("        return ").append(u.mainFiles).append(";\n");
        sb.append("    }\n\n");
        if (!u.deps.isEmpty()) {
            sb.append("    public int upstreamSize() {\n");
            sb.append("        return ");
            for (int i = 0; i < u.deps.size(); i++) sb.append(i == 0 ? "" : " + ").append("upstream").append(i).append(".size()");
            sb.append(";\n    }\n\n");
        }
        sb.append("    public ").append(rec(u, 2)).append(" sample(long id) {\n");
        sb.append("        return new ").append(rec(u, 2)).append("(id, \"").append(u.name).append("\", 1);\n");
        sb.append("    }\n");
        for (int i = 0; i < u.deps.size(); i++) {
            Dep d = u.deps.get(i);
            if (!d.api) continue;
            // An upstream type in a public signature: this is why the edge is an 'api' dependency in Gradle.
            sb.append("\n    public ").append(rec(d.target, 2)).append(" upstreamSample").append(i).append("(long id) {\n");
            sb.append("        return upstream").append(i).append(".sample(id);\n");
            sb.append("    }\n");
        }
        if (u.core()) {
            // Guava type in a public signature: core units declare Guava as an 'api' dependency in Gradle.
            sb.append("\n    public ImmutableList<").append(rec(u, 2)).append("> samples(int count) {\n");
            sb.append("        ImmutableList.Builder<").append(rec(u, 2)).append("> out = ImmutableList.builder();\n");
            sb.append("        for (int i = 0; i < count; i++) {\n");
            sb.append("            out.add(sample(i));\n");
            sb.append("        }\n");
            sb.append("        return out.build();\n");
            sb.append("    }\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

    static String facadeTest(Unit u) {
        List<String> imports = new ArrayList<>(List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.ValueSource"));
        StringBuilder sb = new StringBuilder(header(u, imports));
        String c = u.facade();
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void describesItself() {\n");
        sb.append("        assertThat(new ").append(c).append("().describe()).contains(\"").append(u.name).append("\");\n");
        sb.append("        assertThat(").append(c).append(".instance().size()).isEqualTo(").append(u.mainFiles).append(");\n");
        if (!u.deps.isEmpty()) sb.append("        assertThat(").append(c).append(".instance().upstreamSize()).isPositive();\n");
        if (u.core()) sb.append("        assertThat(").append(c).append(".instance().samples(5)).hasSize(5);\n");
        sb.append("    }\n\n");
        sb.append("    @ParameterizedTest\n    @ValueSource(longs = {1, 42, 1000, 123456789})\n");
        sb.append("    void mixIsDeterministic(long x) {\n");
        sb.append("        ").append(c).append(" facade = ").append(c).append(".instance();\n");
        sb.append("        assertThat(facade.mix(x)).isEqualTo(facade.mix(x));\n");
        sb.append("        assertThat(facade.sample(x).id()).isEqualTo(x);\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String record(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of("com.google.common.base.Preconditions")));
        sb.append("/**\n * Value type {@code ").append(c).append("}.\n */\n");
        sb.append("public record ").append(c).append("(long id, String name, int weight) {\n");
        sb.append("    private static final long SALT = ").append(f.index * 7L + u.salt % 97).append("L;\n\n");
        sb.append("    public ").append(c).append(" {\n");
        sb.append("        Preconditions.checkArgument(id >= 0, \"id must be non-negative: %s\", id);\n");
        sb.append("        Preconditions.checkNotNull(name, \"name\");\n");
        sb.append("    }\n\n");
        sb.append("    public long score() {\n");
        sb.append("        return id * 31 + (long) name.length() * weight + SALT;\n");
        sb.append("    }\n\n");
        sb.append("    public boolean heavierThan(").append(c).append(" other) {\n");
        sb.append("        return weight > other.weight();\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String recordTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "static org.assertj.core.api.Assertions.assertThatThrownBy",
                "java.util.ArrayList", "java.util.Comparator", "java.util.List",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.ValueSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void validatesAndCopies() {\n");
        sb.append("        ").append(c).append(" a = new ").append(c).append("(1, \"a\", 2);\n");
        sb.append("        assertThat(a).isEqualTo(new ").append(c).append("(1, \"a\", 2));\n");
        sb.append("        assertThat(new ").append(c).append("(1, \"a\", 3).heavierThan(a)).isTrue();\n");
        sb.append("        assertThatThrownBy(() -> new ").append(c).append("(-1, \"a\", 2)).isInstanceOf(IllegalArgumentException.class);\n");
        sb.append("    }\n\n");
        sb.append("    @ParameterizedTest\n    @ValueSource(ints = {10, 250, 2000})\n");
        sb.append("    void sortsByScore(int n) {\n");
        sb.append("        List<").append(c).append("> items = new ArrayList<>();\n");
        sb.append("        for (int i = 0; i < n; i++) {\n");
        sb.append("            items.add(new ").append(c).append("((i * 7919L) % n, \"n\" + i, i % 13));\n");
        sb.append("        }\n");
        sb.append("        items.sort(Comparator.comparingLong(").append(c).append("::score));\n");
        sb.append("        long loopSum = 0;\n");
        sb.append("        for (").append(c).append(" r : items) {\n");
        sb.append("            loopSum += r.score();\n");
        sb.append("        }\n");
        sb.append("        assertThat(items.stream().mapToLong(").append(c).append("::score).sum()).isEqualTo(loopSum);\n");
        sb.append("        assertThat(items).isSortedAccordingTo(Comparator.comparingLong(").append(c).append("::score));\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    /**
     * Services: plain syntax (they are mutation targets in S4), reference their own records, use Guava internally,
     * and mix in one dependency's facade (an 'implementation' use: the type stays out of the public API).
     */
    static String service(Unit u, FileSpec f) {
        String c = u.cls(f);
        String r = rec(u, f.recordRef);
        List<String> imports = new ArrayList<>(List.of("com.google.common.collect.ImmutableList", "java.util.List"));
        if (f.algo1 == Algo.FACTORIAL_DIGIT_SUM || f.algo2 == Algo.FACTORIAL_DIGIT_SUM) imports.add("java.math.BigInteger");
        if (u.slf4j()) { imports.add("org.slf4j.Logger"); imports.add("org.slf4j.LoggerFactory"); }
        if (f.upstream != null && !f.upstream.target.pkg.equals(u.pkg)) imports.add(f.upstream.target.pkg + "." + f.upstream.target.facade());
        StringBuilder sb = new StringBuilder(header(u, imports));
        sb.append("/**\n * Service {@code ").append(c).append("} of unit {@code ").append(u.name).append("}.\n */\n");
        sb.append("public final class ").append(c).append(" {\n");
        if (u.slf4j()) sb.append("    private static final Logger LOG = LoggerFactory.getLogger(").append(c).append(".class);\n\n");
        sb.append("    private final ").append(r).append(" seed;\n");
        if (f.upstream != null) sb.append("    private final ").append(f.upstream.target.facade()).append(" upstream;\n");
        sb.append("\n    public ").append(c).append("() {\n");
        sb.append("        this.seed = new ").append(r).append("(").append(f.index).append("L, \"").append(u.name).append("-").append(f.index).append("\", ").append(1 + f.index % 7).append(");\n");
        if (f.upstream != null) sb.append("        this.upstream = ").append(f.upstream.target.facade()).append(".instance();\n");
        sb.append("    }\n\n");
        sb.append("    public String describe() {\n");
        sb.append("        return \"").append(c).append("[\" + seed.name() + \"]\";\n");
        sb.append("    }\n\n");
        sb.append(algoSource(f.algo1)).append("\n");
        sb.append(algoSource(f.algo2)).append("\n");
        sb.append("    public long checksum(int rounds) {\n");
        sb.append("        long acc = seed.score();\n");
        sb.append("        for (int i = 0; i < rounds; i++) {\n");
        sb.append(f.upstream != null ? "            acc = acc * 31 + upstream.mix(i);\n" : "            acc = acc * 31 + i;\n");
        sb.append("            acc ^= acc >>> 17;\n");
        sb.append("        }\n");
        if (u.slf4j()) sb.append("        LOG.debug(\"checksum({}) = {}\", rounds, acc);\n");
        sb.append("        return acc;\n");
        sb.append("    }\n\n");
        sb.append("    public List<").append(r).append("> batch(int size) {\n");
        sb.append("        ImmutableList.Builder<").append(r).append("> out = ImmutableList.builder();\n");
        sb.append("        for (int i = 0; i < size; i++) {\n");
        sb.append("            out.add(new ").append(r).append("(seed.id(), seed.name(), i));\n");
        sb.append("        }\n");
        sb.append("        return out.build();\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String csvRows(long[][] rows) {
        return Arrays.stream(rows).map(r -> "\"" + r[0] + ", " + r[1] + "\"").collect(Collectors.joining(", "));
    }

    /** The S7 target: plain syntax; the first method is the one gradle-profiler changes. */
    static String serviceTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.CsvSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void describesItself() {\n");
        sb.append("        assertThat(new ").append(c).append("().describe()).startsWith(\"").append(c).append("[\");\n");
        sb.append("    }\n\n");
        for (int k = 0; k < 2; k++) {
            Algo a = k == 0 ? f.algo1 : f.algo2;
            long[][] rows = k == 0 ? f.rows1 : f.rows2;
            String m = algoMethod(a);
            sb.append("    @ParameterizedTest\n    @CsvSource({").append(csvRows(rows)).append("})\n");
            sb.append("    void ").append(m).append("(int input, long expected) {\n");
            sb.append("        assertThat(new ").append(c).append("().").append(m).append("(input)).isEqualTo(expected);\n");
            sb.append("    }\n\n");
        }
        sb.append("    @Test\n    void checksumIsStable() {\n");
        sb.append("        ").append(c).append(" service = new ").append(c).append("();\n");
        sb.append("        assertThat(service.checksum(500)).isEqualTo(service.checksum(500));\n");
        sb.append("        assertThat(service.batch(20)).hasSize(20);\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String shape(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of()));
        sb.append("/**\n * Closed hierarchy {@code ").append(c).append("}: sealed interface, records, pattern matching.\n */\n");
        sb.append("public sealed interface ").append(c).append(" permits ").append(c).append(".Circle, ").append(c).append(".Rect, ").append(c).append(".Tri {\n\n");
        sb.append("    record Circle(double r) implements ").append(c).append(" {\n    }\n\n");
        sb.append("    record Rect(double w, double h) implements ").append(c).append(" {\n    }\n\n");
        sb.append("    record Tri(double b, double h) implements ").append(c).append(" {\n    }\n\n");
        sb.append("    static double area(").append(c).append(" s) {\n");
        sb.append("        return switch (s) {\n");
        sb.append("            case Circle(double r) -> Math.PI * r * r;\n");
        sb.append("            case Rect(double w, double h) -> w * h;\n");
        sb.append("            case Tri(double b, double h) -> 0.5 * b * h;\n");
        sb.append("        };\n    }\n\n");
        sb.append("    static String label(").append(c).append(" s) {\n");
        sb.append("        return switch (s) {\n");
        sb.append("            case Circle ci when ci.r() > ").append(5 + f.index % 10).append(" -> \"large circle\";\n");
        sb.append("            case Circle ci -> \"circle\";\n");
        sb.append("            case Rect re -> \"rect\";\n");
        sb.append("            case Tri tr -> \"tri\";\n");
        sb.append("        };\n    }\n}\n");
        return sb.toString();
    }

    static String shapeTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        int threshold = 5 + f.index % 10;
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "static org.assertj.core.api.Assertions.within",
                "java.util.ArrayList", "java.util.List",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.CsvSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void sumsAndLabels() {\n");
        sb.append("        List<").append(c).append("> shapes = new ArrayList<>();\n");
        sb.append("        for (int k = 1; k <= 3000; k++) {\n");
        sb.append("            shapes.add(k % 3 == 0 ? new ").append(c).append(".Circle(k % 17) : k % 3 == 1 ? new ")
                .append(c).append(".Rect(k, 2) : new ").append(c).append(".Tri(k, 3));\n");
        sb.append("        }\n");
        sb.append("        double loop = 0;\n");
        sb.append("        for (").append(c).append(" s : shapes) {\n");
        sb.append("            loop += ").append(c).append(".area(s);\n");
        sb.append("        }\n");
        sb.append("        assertThat(shapes.stream().mapToDouble(").append(c).append("::area).sum()).isCloseTo(loop, within(1e-3));\n");
        sb.append("        assertThat(").append(c).append(".label(new ").append(c).append(".Circle(").append(threshold + 1).append("))).isEqualTo(\"large circle\");\n");
        sb.append("        assertThat(").append(c).append(".label(new ").append(c).append(".Rect(1, 1))).isEqualTo(\"rect\");\n");
        sb.append("    }\n\n");
        int a = 2 + f.index % 9, b = 3 + f.index % 7;
        sb.append("    @ParameterizedTest\n    @CsvSource({\"").append(a).append(", ").append(b).append(", ").append(a * b).append(".0, ")
                .append(0.5 * a * b).append("\", \"").append(b + 10).append(", ").append(a).append(", ").append((b + 10) * a).append(".0, ")
                .append(0.5 * (b + 10) * a).append("\", \"1, 1, 1.0, 0.5\"})\n");
        sb.append("    void rectangleAndTriangleArea(double w, double h, double rect, double tri) {\n");
        sb.append("        assertThat(").append(c).append(".area(new ").append(c).append(".Rect(w, h))).isCloseTo(rect, within(1e-9));\n");
        sb.append("        assertThat(").append(c).append(".area(new ").append(c).append(".Tri(w, h))).isCloseTo(tri, within(1e-9));\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String enumType(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of()));
        sb.append("/**\n * Enumeration {@code ").append(c).append("}.\n */\n");
        sb.append("public enum ").append(c).append(" {\n    ALPHA, BETA, GAMMA, DELTA;\n\n");
        sb.append("    public int weight() {\n");
        sb.append("        return switch (this) {\n");
        sb.append("            case ALPHA -> ").append(1 + f.index % 5).append(";\n");
        sb.append("            case BETA -> ").append(2 + f.index % 5).append(";\n");
        sb.append("            case GAMMA -> ").append(3 + f.index % 5).append(";\n");
        sb.append("            case DELTA -> ").append(4 + f.index % 5).append(";\n");
        sb.append("        };\n    }\n}\n");
        return sb.toString();
    }

    static String enumTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.EnumSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void weightsIncrease() {\n");
        sb.append("        int previous = 0;\n");
        sb.append("        for (").append(c).append(" k : ").append(c).append(".values()) {\n");
        sb.append("            assertThat(k.weight()).isGreaterThan(previous);\n");
        sb.append("            previous = k.weight();\n");
        sb.append("        }\n    }\n\n");
        sb.append("    @ParameterizedTest\n    @EnumSource(").append(c).append(".class)\n");
        sb.append("    void weightIsPositive(").append(c).append(" kind) {\n");
        sb.append("        assertThat(kind.weight()).isPositive();\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String json(Unit u, FileSpec f) {
        String c = u.cls(f);
        String r = rec(u, f.recordRef);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "com.fasterxml.jackson.core.JsonProcessingException",
                "com.fasterxml.jackson.databind.ObjectMapper",
                "java.io.UncheckedIOException")));
        sb.append("/**\n * JSON codec for {@link ").append(r).append("}.\n */\n");
        sb.append("public final class ").append(c).append(" {\n");
        sb.append("    private static final ObjectMapper MAPPER = new ObjectMapper();\n\n");
        sb.append("    public String write(").append(r).append(" value) {\n");
        sb.append("        try {\n            return MAPPER.writeValueAsString(value);\n");
        sb.append("        } catch (JsonProcessingException e) {\n            throw new UncheckedIOException(e);\n        }\n    }\n\n");
        sb.append("    public ").append(r).append(" read(String json) {\n");
        sb.append("        try {\n            return MAPPER.readValue(json, ").append(r).append(".class);\n");
        sb.append("        } catch (JsonProcessingException e) {\n            throw new UncheckedIOException(e);\n        }\n    }\n}\n");
        return sb.toString();
    }

    static String jsonTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        String r = rec(u, f.recordRef);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.ValueSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void writesFields() {\n");
        sb.append("        assertThat(new ").append(c).append("().write(new ").append(r).append("(1, \"a\", 2))).contains(\"\\\"name\\\":\\\"a\\\"\");\n");
        sb.append("    }\n\n");
        sb.append("    @ParameterizedTest\n    @ValueSource(longs = {1, 77, 9001})\n");
        sb.append("    void roundTrips(long id) {\n");
        sb.append("        ").append(c).append(" codec = new ").append(c).append("();\n");
        sb.append("        ").append(r).append(" value = new ").append(r).append("(id, \"n\" + id, 3);\n");
        sb.append("        assertThat(codec.read(codec.write(value))).isEqualTo(value);\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    static String mapper(Unit u, FileSpec f) {
        String c = u.cls(f);
        String r = rec(u, f.recordRef);
        StringBuilder sb = new StringBuilder(header(u, List.of("org.mapstruct.Mapper", "org.mapstruct.factory.Mappers")));
        sb.append("/**\n * MapStruct mapper between {@link ").append(r).append("} and its view. The implementation is generated at compile time.\n */\n");
        sb.append("@Mapper\npublic interface ").append(c).append(" {\n");
        sb.append("    ").append(c).append(" INSTANCE = Mappers.getMapper(").append(c).append(".class);\n\n");
        sb.append("    record View(long id, String name, int weight) {\n    }\n\n");
        sb.append("    View toView(").append(r).append(" source);\n\n");
        sb.append("    ").append(r).append(" fromView(View view);\n}\n");
        return sb.toString();
    }

    static String mapperTest(Unit u, FileSpec f) {
        String c = u.cls(f);
        String r = rec(u, f.recordRef);
        StringBuilder sb = new StringBuilder(header(u, List.of(
                "static org.assertj.core.api.Assertions.assertThat",
                "org.junit.jupiter.api.Test",
                "org.junit.jupiter.params.ParameterizedTest",
                "org.junit.jupiter.params.provider.ValueSource")));
        sb.append("class ").append(c).append("Test {\n\n");
        sb.append("    @Test\n    void mapsName() {\n");
        sb.append("        assertThat(").append(c).append(".INSTANCE.toView(new ").append(r).append("(1, \"x\", 2)).name()).isEqualTo(\"x\");\n");
        sb.append("    }\n\n");
        sb.append("    @ParameterizedTest\n    @ValueSource(longs = {3, 141, 59265})\n");
        sb.append("    void mapsBothWays(long id) {\n");
        sb.append("        ").append(r).append(" value = new ").append(r).append("(id, \"m\" + id, 5);\n");
        sb.append("        ").append(c).append(".View view = ").append(c).append(".INSTANCE.toView(value);\n");
        sb.append("        assertThat(view.id()).isEqualTo(id);\n");
        sb.append("        assertThat(").append(c).append(".INSTANCE.fromView(view)).isEqualTo(value);\n");
        sb.append("    }\n}\n");
        return sb.toString();
    }

    // ---------------------------------------------------------------------------------------------------------
    // Build files
    // ---------------------------------------------------------------------------------------------------------
    static String versionCatalog() {
        StringBuilder sb = new StringBuilder("# Generated. Shared by all modules and by the convention plugin in build-logic.\n[versions]\n");
        LIB_VERSIONS.forEach((k, v) -> sb.append(k).append(" = \"").append(v).append("\"\n"));
        sb.append("""

                [libraries]
                junit-bom = { module = "org.junit:junit-bom", version.ref = "junit" }
                junit-jupiter = { module = "org.junit.jupiter:junit-jupiter" }
                junit-platform-launcher = { module = "org.junit.platform:junit-platform-launcher" }
                assertj-core = { module = "org.assertj:assertj-core", version.ref = "assertj" }
                jackson-databind = { module = "com.fasterxml.jackson.core:jackson-databind", version.ref = "jackson" }
                guava = { module = "com.google.guava:guava", version.ref = "guava" }
                slf4j-api = { module = "org.slf4j:slf4j-api", version.ref = "slf4j" }
                slf4j-nop = { module = "org.slf4j:slf4j-nop", version.ref = "slf4j" }
                mapstruct = { module = "org.mapstruct:mapstruct", version.ref = "mapstruct" }
                mapstruct-processor = { module = "org.mapstruct:mapstruct-processor", version.ref = "mapstruct" }
                """);
        return sb.toString();
    }

    static String buildLogicSettings() {
        return """
                dependencyResolutionManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = "build-logic"
                """;
    }

    static String buildLogicBuild() {
        return """
                plugins {
                    `kotlin-dsl`
                }
                """;
    }

    static String conventionPlugin() {
        return """
                // Convention plugin applied by every module: Java 21 library, JUnit Platform tests.
                // Same settings as the Maven parent POM: --release 21, UTF-8, one test JVM per module (512 MB heap), tests run
                // sequentially, no HTML test report.
                plugins {
                    `java-library`
                }

                group = "%s"
                version = "%s"

                val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

                java {
                    toolchain {
                        languageVersion = JavaLanguageVersion.of(21)
                    }
                }

                tasks.withType<JavaCompile>().configureEach {
                    options.encoding = "UTF-8"
                    // Maven passes --release 21 (maven.compiler.release); pass the same flag here.
                    options.release = 21
                }

                dependencies {
                    testImplementation(platform(libs.findLibrary("junit-bom").get()))
                    testImplementation(libs.findLibrary("junit-jupiter").get())
                    testImplementation(libs.findLibrary("assertj-core").get())
                    testRuntimeOnly(libs.findLibrary("junit-platform-launcher").get())
                    testRuntimeOnly(libs.findLibrary("slf4j-nop").get())
                }

                tasks.withType<Test>().configureEach {
                    useJUnitPlatform()
                    // PLAN.md decision 14: same test JVM heap as surefire's argLine in the Maven build.
                    maxHeapSize = "512m"
                    // PLAN.md decision 13: surefire writes XML and text reports only, so no HTML report here.
                    // The JUnit XML report stays on.
                    reports.html.required = false
                }
                """.formatted(GROUP, VERSION);
    }

    static String settingsGradle(Model m) {
        StringBuilder sb = new StringBuilder("""
                pluginManagement {
                    includeBuild("build-logic")
                }

                dependencyResolutionManagement {
                    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
                    repositories {
                        mavenCentral()
                    }
                }

                """);
        sb.append("rootProject.name = \"bench-").append(m.shape.name()).append("\"\n");
        if (!m.shape.monolith()) {
            sb.append("\n");
            for (Unit u : m.units) sb.append("include(\"").append(u.name).append("\")\n");
        }
        return sb.toString();
    }

    /** Gradle dependencies of one physical module (all units of the monolith merged). */
    static String gradleDependencies(List<Unit> units, boolean monolith) {
        Map<String, String> lines = new LinkedHashMap<>();  // dependency notation -> configuration
        for (Unit u : units) {
            if (!monolith) {
                for (Dep d : u.deps) {
                    lines.put("project(\":" + d.target.name + "\")", d.api ? "api" : "implementation");
                }
            }
        }
        boolean core = units.stream().anyMatch(Unit::core) && !monolith;
        lines.put("libs.guava", core ? "api" : "implementation");
        if (units.stream().anyMatch(u -> u.jackson)) lines.put("libs.jackson.databind", "implementation");
        if (units.stream().anyMatch(Unit::slf4j)) lines.put("libs.slf4j.api", "implementation");
        StringBuilder sb = new StringBuilder("plugins {\n    id(\"bench.java-library\")\n}\n\ndependencies {\n");
        lines.forEach((dep, conf) -> sb.append("    ").append(conf).append("(").append(dep).append(")\n"));
        if (units.stream().anyMatch(u -> u.mapstruct)) {
            sb.append("    implementation(libs.mapstruct)\n");
            sb.append("    annotationProcessor(libs.mapstruct.processor)\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

    static String pomHeader() {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>
                """;
    }

    static String dep(String g, String a, String v, String scope, String indent) {
        StringBuilder sb = new StringBuilder();
        sb.append(indent).append("<dependency>\n");
        sb.append(indent).append("    <groupId>").append(g).append("</groupId>\n");
        sb.append(indent).append("    <artifactId>").append(a).append("</artifactId>\n");
        if (v != null) sb.append(indent).append("    <version>").append(v).append("</version>\n");
        if (scope != null) sb.append(indent).append("    <scope>").append(scope).append("</scope>\n");
        sb.append(indent).append("</dependency>\n");
        return sb.toString();
    }

    /** Parent sections shared by the aggregator POM and the monolith's single POM. */
    static String pomManagedSections(String ownDependencies, String testDepsComment) {
        String i2 = "        ", i3 = "            ";
        StringBuilder sb = new StringBuilder();
        sb.append("\n    <properties>\n");
        sb.append("        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>\n");
        sb.append("        <maven.compiler.release>21</maven.compiler.release>\n");
        LIB_VERSIONS.forEach((k, v) -> sb.append("        <").append(k).append(".version>").append(v).append("</").append(k).append(".version>\n"));
        sb.append("    </properties>\n\n");
        sb.append("    <dependencyManagement>\n        <dependencies>\n");
        sb.append(i3).append("<dependency>\n");
        sb.append(i3).append("    <groupId>org.junit</groupId>\n");
        sb.append(i3).append("    <artifactId>junit-bom</artifactId>\n");
        sb.append(i3).append("    <version>${junit.version}</version>\n");
        sb.append(i3).append("    <type>pom</type>\n");
        sb.append(i3).append("    <scope>import</scope>\n");
        sb.append(i3).append("</dependency>\n");
        sb.append(dep("org.assertj", "assertj-core", "${assertj.version}", null, i3));
        sb.append(dep("com.fasterxml.jackson.core", "jackson-databind", "${jackson.version}", null, i3));
        sb.append(dep("com.google.guava", "guava", "${guava.version}", null, i3));
        sb.append(dep("org.slf4j", "slf4j-api", "${slf4j.version}", null, i3));
        sb.append(dep("org.slf4j", "slf4j-nop", "${slf4j.version}", null, i3));
        sb.append(dep("org.mapstruct", "mapstruct", "${mapstruct.version}", null, i3));
        sb.append("        </dependencies>\n    </dependencyManagement>\n\n");
        sb.append(testDepsComment);
        sb.append("    <dependencies>\n");
        sb.append(ownDependencies);
        sb.append(dep("org.junit.jupiter", "junit-jupiter", null, "test", i2));
        sb.append(dep("org.assertj", "assertj-core", null, "test", i2));
        sb.append(dep("org.slf4j", "slf4j-nop", null, "test", i2));
        sb.append("    </dependencies>\n\n");
        sb.append("    <build>\n        <!-- Every plugin of the jar lifecycle is pinned, so Maven 3.9 and Maven 4 run the same plugin versions. -->\n");
        sb.append("        <pluginManagement>\n            <plugins>\n");
        MAVEN_PLUGINS.forEach((a, v) -> {
            sb.append(i3).append("    <plugin>\n");
            sb.append(i3).append("        <groupId>org.apache.maven.plugins</groupId>\n");
            sb.append(i3).append("        <artifactId>").append(a).append("</artifactId>\n");
            sb.append(i3).append("        <version>").append(v).append("</version>\n");
            if (a.equals("maven-surefire-plugin")) {
                // PLAN.md decision 14: one test JVM per module (surefire default) with the same heap as Gradle's test task.
                sb.append(i3).append("        <configuration>\n");
                sb.append(i3).append("            <argLine>-Xmx512m</argLine>\n");
                sb.append(i3).append("        </configuration>\n");
            }
            sb.append(i3).append("    </plugin>\n");
        });
        sb.append("            </plugins>\n        </pluginManagement>\n");
        return sb.toString();
    }

    static String compilerProcessorPlugin(String indent) {
        return indent + "<plugin>\n"
                + indent + "    <groupId>org.apache.maven.plugins</groupId>\n"
                + indent + "    <artifactId>maven-compiler-plugin</artifactId>\n"
                + indent + "    <configuration>\n"
                + indent + "        <annotationProcessorPaths>\n"
                + indent + "            <path>\n"
                + indent + "                <groupId>org.mapstruct</groupId>\n"
                + indent + "                <artifactId>mapstruct-processor</artifactId>\n"
                + indent + "                <version>${mapstruct.version}</version>\n"
                + indent + "            </path>\n"
                + indent + "        </annotationProcessorPaths>\n"
                + indent + "    </configuration>\n"
                + indent + "</plugin>\n";
    }

    static String parentPom(Model m) {
        StringBuilder sb = new StringBuilder(pomHeader());
        sb.append("\n    <groupId>").append(GROUP).append("</groupId>\n");
        sb.append("    <artifactId>bench-").append(m.shape.name()).append("</artifactId>\n");
        sb.append("    <version>").append(VERSION).append("</version>\n");
        sb.append("    <packaging>pom</packaging>\n\n");
        sb.append("    <modules>\n");
        for (Unit u : m.units) sb.append("        <module>").append(u.name).append("</module>\n");
        sb.append("    </modules>\n");
        sb.append(pomManagedSections("", "    <!-- Test dependencies of every module, as the Gradle convention plugin adds them. -->\n"));
        sb.append("    </build>\n</project>\n");
        return sb.toString();
    }

    static List<String> externalArtifacts(List<Unit> units) {
        List<String> out = new ArrayList<>();
        out.add("com.google.guava:guava");
        if (units.stream().anyMatch(u -> u.jackson)) out.add("com.fasterxml.jackson.core:jackson-databind");
        if (units.stream().anyMatch(Unit::slf4j)) out.add("org.slf4j:slf4j-api");
        if (units.stream().anyMatch(u -> u.mapstruct)) out.add("org.mapstruct:mapstruct");
        return out;
    }

    static String modulePom(Model m, Unit u) {
        StringBuilder sb = new StringBuilder(pomHeader());
        sb.append("\n    <parent>\n");
        sb.append("        <groupId>").append(GROUP).append("</groupId>\n");
        sb.append("        <artifactId>bench-").append(m.shape.name()).append("</artifactId>\n");
        sb.append("        <version>").append(VERSION).append("</version>\n");
        sb.append("    </parent>\n\n");
        sb.append("    <artifactId>").append(u.name).append("</artifactId>\n\n");
        sb.append("    <dependencies>\n");
        for (Dep d : u.deps) sb.append(dep(GROUP, d.target.name, "${project.version}", null, "        "));
        for (String ga : externalArtifacts(List.of(u))) {
            String[] p = ga.split(":");
            sb.append(dep(p[0], p[1], null, null, "        "));
        }
        sb.append("    </dependencies>\n");
        if (u.mapstruct) {
            sb.append("\n    <build>\n        <plugins>\n");
            sb.append(compilerProcessorPlugin("            "));
            sb.append("        </plugins>\n    </build>\n");
        }
        sb.append("</project>\n");
        return sb.toString();
    }

    static String monolithPom(Model m) {
        StringBuilder sb = new StringBuilder(pomHeader());
        sb.append("\n    <groupId>").append(GROUP).append("</groupId>\n");
        sb.append("    <artifactId>bench-").append(m.shape.name()).append("</artifactId>\n");
        sb.append("    <version>").append(VERSION).append("</version>\n");
        StringBuilder own = new StringBuilder();
        for (String ga : externalArtifacts(m.units)) {
            String[] p = ga.split(":");
            own.append(dep(p[0], p[1], null, null, "        "));
        }
        String managed = pomManagedSections(own.toString(), "");
        sb.append(managed);
        sb.append("        <plugins>\n");
        sb.append(compilerProcessorPlugin("            "));
        sb.append("        </plugins>\n");
        sb.append("    </build>\n</project>\n");
        return sb.toString();
    }

    // ---------------------------------------------------------------------------------------------------------
    // gradle-profiler scenarios (S1-S8 x six configurations)
    // ---------------------------------------------------------------------------------------------------------
    static String scenarios(Model m, String s4File, String s5File, String s7File) {
        String shape = m.shape.name();
        StringBuilder sb = new StringBuilder();
        sb.append("# Generated by generator/Generator.java for shape '").append(shape).append("'. Do not edit; regenerate.\n");
        sb.append("""
                # Scenarios 1-8 of PLAN.md for the six build configurations. Each configuration runs against its own work copy
                # (scripts/prepare-generated-workdirs.sh), selected with --project-dir; run one configuration per gradle-profiler
                # invocation (scripts/phase4-run.sh). Warm-ups and iterations come from scenarios/iteration-counts.csv
                # (PLAN.md decision 19: one count per project x scenario row, same for all six configurations).
                # --warmups/--iterations on the command line override them (quick checks only).
                # ${ROOT}, ${M2_REPO}, ${BENCH_HOME} come from scripts/env.sh (HOCON environment substitution).
                #
                # Mutator mapping (PLAN.md decisions 11 and 16):
                #   S4 apply-non-abi-change-to on a service in a leaf unit (no dependents)
                #   S5 apply-non-abi-change-to on the facade of the core unit with the most transitive dependents
                #   S6 apply-abi-change-to on that same core facade
                #   S7 apply-non-abi-change-to on a test class (the S4 service's test)
                # Tuned configurations run S1/S2 with the build cache OFF (S8 is the cache scenario). S3-S7 run with the
                # full tuned setup, build cache on. S8 exists only for tuned configurations: the default configurations
                # have no build cache.
                # S8 (PLAN.md decisions 26, 27): before each build, outside the timed build, Gradle runs 'clean'
                # (cleanup-tasks) and Maven's work copy gets every module's target/ emptied (clear-dir); the timed build
                # is 'build' / 'verify' with the cache on, so it measures restoring from the cache, not deleting the
                # previous iteration's output. gradle-profiler rejects clear-dir between builds of a reused Gradle daemon.

                """);
        sb.append("s4-file = \"").append(s4File).append("\"\n");
        sb.append("s5-file = \"").append(s5File).append("\"\n");
        sb.append("s7-file = \"").append(s7File).append("\"\n\n");
        List<String> dirs = m.shape.monolith() ? List.of("") : m.units.stream().map(u -> u.name + "/").toList();
        for (String[] t : new String[][] {{"maven", "target"}}) {
            sb.append("s8-clear-").append(t[0]).append(" = [\n  { target = \"").append(t[1]).append("\", schedule = BUILD }\n");
            for (String d : dirs) if (!d.isEmpty()) sb.append("  { target = \"").append(d).append(t[1]).append("\", schedule = BUILD }\n");
            sb.append("]\n");
        }
        sb.append("\n");
        sb.append("# Heap goes through gradle-args, not jvm-args (jvm-args invalidates the configuration cache in cli mode).\n");
        sb.append("gradle-default-args = [\"--offline\", \"-Dorg.gradle.jvmargs=").append(HEAP).append("\"]\n");
        sb.append("gradle-tuned-args = ${gradle-default-args} [\"--configuration-cache\", \"--parallel\", \"--build-cache\"]\n");
        sb.append("gradle-tuned-nocache-args = ${gradle-default-args} [\"--configuration-cache\", \"--parallel\", \"--no-build-cache\"]\n\n");
        sb.append("""
                maven-sysprops {
                  "maven.repo.local" = ${M2_REPO}
                }
                maven39-tuned-sysprops = ${maven-sysprops} {
                  "maven.build.cache.location" = ${BENCH_HOME}"/build-cache/generated-%1$s/maven39-mvnd"
                  "mvnd.maxHeapSize" = "2g"
                }
                maven4-tuned-sysprops = ${maven-sysprops} {
                  "maven.build.cache.location" = ${BENCH_HOME}"/build-cache/generated-%1$s/maven4-mvnd"
                  "mvnd.maxHeapSize" = "2g"
                }
                maven-default-flags = ["-B", "-o", "-ntp"]
                maven-tuned-flags = ["-B", "-o", "-ntp", "-T", "1C"]
                maven-tuned-nocache-flags = ${maven-tuned-flags} ["-Dmaven.build.cache.enabled=false"]
                maven39-home = ${ROOT}"/tools/apache-maven-3.9.16"
                maven4-home = ${ROOT}"/tools/apache-maven-4.0.0-rc-3"
                mvnd1-home = ${ROOT}"/tools/shims/mvnd1"
                mvnd2-home = ${ROOT}"/tools/shims/mvnd2"

                """.formatted(shape));

        record Sc(String id, String title, String[] gradleTasks, String[] mavenGoals, String mutator, String file,
                  boolean cleanCacheOff, boolean defaults) {}
        List<Sc> list = List.of(
                new Sc("s1", "S1 clean build, no tests", new String[] {"clean", "assemble"}, new String[] {"clean", "package", "-DskipTests"}, null, null, true, true),
                new Sc("s2", "S2 clean build with tests", new String[] {"clean", "build"}, new String[] {"clean", "verify"}, null, null, true, true),
                new Sc("s3", "S3 no-op build", new String[] {"build"}, new String[] {"verify"}, null, null, false, true),
                new Sc("s4", "S4 non-ABI change in a leaf unit", new String[] {"build"}, new String[] {"verify"}, "apply-non-abi-change-to", "s4-file", false, true),
                new Sc("s5", "S5 non-ABI change in a core unit", new String[] {"build"}, new String[] {"verify"}, "apply-non-abi-change-to", "s5-file", false, true),
                new Sc("s6", "S6 ABI change in a core unit", new String[] {"build"}, new String[] {"verify"}, "apply-abi-change-to", "s5-file", false, true),
                new Sc("s7", "S7 test-only change", new String[] {"build"}, new String[] {"verify"}, "apply-non-abi-change-to", "s7-file", false, true),
                new Sc("s8", "S8 local build cache, clean checkout", new String[] {"build"}, new String[] {"verify"}, null, null, false, false));
        for (Sc s : list) {
            sb.append("# ---------- ").append(s.title()).append(" ----------\n");
            String gTasks = arr(s.gradleTasks());
            String mGoals = arr(s.mavenGoals());
            String mut = s.mutator() == null ? "" : "\n  " + s.mutator() + " = ${" + s.file() + "}";
            String clearG = s.id().equals("s8") ? "\n  cleanup-tasks = [\"clean\"]" : "";
            String clearM = s.id().equals("s8") ? "\n  clear-dir = ${s8-clear-maven}" : "";
            String tunedG = s.cleanCacheOff() ? "${gradle-tuned-nocache-args}" : "${gradle-tuned-args}";
            String tunedM = s.cleanCacheOff() ? "${maven-tuned-nocache-flags}" : "${maven-tuned-flags}";
            String cacheNote = s.cleanCacheOff() ? ", build cache off" : "";
            int[] c = COUNTS.get(shape + "," + s.id());
            if (c == null) throw new IllegalStateException("no iteration count for " + shape + "," + s.id() + " in " + COUNTS_FILE);
            String cnt = "\n  warm-ups = " + c[0] + "\n  iterations = " + c[1];
            if (s.defaults()) {
                sb.append(s.id()).append("_gradle_default {\n  title = \"").append(s.title()).append(" | Gradle default\"\n  tasks = ").append(gTasks)
                        .append("\n  gradle-args = ${gradle-default-args}\n  run-using = cli").append(mut).append(cnt).append("\n}\n");
            }
            sb.append(s.id()).append("_gradle_tuned {\n  title = \"").append(s.title()).append(" | Gradle tuned").append(cacheNote).append("\"\n  tasks = ").append(gTasks)
                    .append("\n  gradle-args = ").append(tunedG).append("\n  run-using = cli").append(mut).append(clearG).append(cnt).append("\n}\n");
            if (s.defaults()) {
                sb.append(s.id()).append("_maven39_default {\n  title = \"").append(s.title()).append(" | Maven 3.9 default\"\n")
                        .append("  maven { home = ${maven39-home}, targets = ${maven-default-flags} ").append(mGoals).append(" }\n")
                        .append("  system-properties = ${maven-sysprops}").append(mut).append(cnt).append("\n}\n");
            }
            sb.append(s.id()).append("_maven39_tuned {\n  title = \"").append(s.title()).append(" | Maven 3.9 tuned (mvnd 1.x)").append(cacheNote).append("\"\n")
                    .append("  maven { home = ${mvnd1-home}, targets = ").append(tunedM).append(" ").append(mGoals).append(" }\n")
                    .append("  system-properties = ${maven39-tuned-sysprops}").append(mut).append(clearM).append(cnt).append("\n}\n");
            if (s.defaults()) {
                sb.append(s.id()).append("_maven4_default {\n  title = \"").append(s.title()).append(" | Maven 4 default\"\n")
                        .append("  maven { home = ${maven4-home}, targets = ${maven-default-flags} ").append(mGoals).append(" }\n")
                        .append("  system-properties = ${maven-sysprops}").append(mut).append(cnt).append("\n}\n");
            }
            sb.append(s.id()).append("_maven4_tuned {\n  title = \"").append(s.title()).append(" | Maven 4 tuned (mvnd 2.x)").append(cacheNote).append("\"\n")
                    .append("  maven { home = ${mvnd2-home}, targets = ").append(tunedM).append(" ").append(mGoals).append(" }\n")
                    .append("  system-properties = ${maven4-tuned-sysprops}").append(mut).append(clearM).append(cnt).append("\n}\n\n");
        }
        return sb.toString();
    }

    // Iteration counts per project x scenario row (PLAN.md decision 19), written by scripts/prephase4-counts.py.
    static Path COUNTS_FILE = Path.of("scenarios/iteration-counts.csv");
    static final Map<String, int[]> COUNTS = new LinkedHashMap<>();

    static void loadCounts() throws IOException {
        List<String> lines = Files.readAllLines(COUNTS_FILE, StandardCharsets.UTF_8);
        List<String> header = null;
        for (String l : lines) {
            if (l.isBlank() || l.startsWith("#")) continue;
            List<String> f = Arrays.asList(l.split(","));
            if (header == null) { header = f; continue; }
            COUNTS.put(f.get(header.indexOf("project")) + "," + f.get(header.indexOf("scenario")),
                    new int[] {Integer.parseInt(f.get(header.indexOf("warmups"))), Integer.parseInt(f.get(header.indexOf("iterations")))});
        }
    }

    static String arr(String[] a) {
        return Arrays.stream(a).map(s -> "\"" + s + "\"").collect(Collectors.joining(", ", "[", "]"));
    }

    // ---------------------------------------------------------------------------------------------------------
    // Model summary (TSV), for the verification scripts and the report
    // ---------------------------------------------------------------------------------------------------------
    static String modelTsv(Model m, String s4, String s5, String s7) {
        StringBuilder sb = new StringBuilder();
        sb.append("# shape=").append(m.shape.name()).append(" units=").append(m.units.size()).append(" depth=").append(m.shape.layers().length)
                .append(" monolith=").append(m.shape.monolith()).append("\n");
        sb.append("# s4-file=").append(s4).append("\n# s5-file=").append(s5).append("\n# s7-file=").append(s7).append("\n");
        sb.append("# core target ").append(m.coreTarget.name).append(": ").append(m.coreTarget.dependents.size()).append(" direct, ")
                .append(transitiveDependents(m.coreTarget)).append(" transitive dependents\n");
        sb.append("unit\tlayer\trole\tmain_files\ttest_files\tmapstruct\tjackson\tdirect_dependents\tdeps\n");
        for (Unit u : m.units) {
            sb.append(u.name).append('\t').append(u.layer).append('\t').append(u.role).append('\t').append(u.mainFiles).append('\t')
                    .append(u.mainFiles).append('\t').append(u.mapstruct).append('\t').append(u.jackson).append('\t')
                    .append(u.dependents.size()).append('\t')
                    .append(u.deps.stream().map(d -> d.target.name + (d.api ? "(api)" : "(impl)")).collect(Collectors.joining(",")))
                    .append('\n');
        }
        return sb.toString();
    }

    // ---------------------------------------------------------------------------------------------------------
    // Output
    // ---------------------------------------------------------------------------------------------------------
    static void generate(Shape shape, long seed, Path outRoot, Path scenariosRoot, Path template) throws IOException {
        Model m = build(shape, seed);
        Path out = outRoot.resolve(shape.name());
        deleteTree(out);
        Files.createDirectories(out);

        // Wrappers: copied byte-for-byte from generator/wrapper-template (Gradle 9.9.3, Maven Wrapper 3.3.4 -> Maven 3.9.16).
        for (String f : List.of("gradlew", "gradlew.bat", "gradle/wrapper/gradle-wrapper.jar", "gradle/wrapper/gradle-wrapper.properties",
                "mvnw", "mvnw.cmd", ".mvn/wrapper/maven-wrapper.properties")) {
            Path dst = out.resolve(f);
            Files.createDirectories(dst.getParent());
            Files.copy(template.resolve(f), dst);
            if (f.equals("gradlew") || f.equals("mvnw")) Files.setPosixFilePermissions(dst, PosixFilePermissions.fromString("rwxr-xr-x"));
        }
        write(out.resolve("gradle/libs.versions.toml"), versionCatalog());
        write(out.resolve("build-logic/settings.gradle.kts"), buildLogicSettings());
        write(out.resolve("build-logic/build.gradle.kts"), buildLogicBuild());
        write(out.resolve("build-logic/src/main/kotlin/bench.java-library.gradle.kts"), conventionPlugin());
        write(out.resolve("settings.gradle.kts"), settingsGradle(m));

        String s4, s5, s7;
        if (shape.monolith()) {
            write(out.resolve("build.gradle.kts"), gradleDependencies(m.units, true));
            write(out.resolve("pom.xml"), monolithPom(m));
            for (Unit u : m.units) writeSources(out, u);
            write(out.resolve("src/main/resources/bench/module.properties"), "shape=" + shape.name() + "\nunits=" + m.units.size() + "\n");
            s4 = "src/main/java/" + m.leafTarget.pkgPath() + "/" + m.leafTarget.cls(m.leafTargetFile) + ".java";
            s5 = "src/main/java/" + m.coreTarget.pkgPath() + "/" + m.coreTarget.facade() + ".java";
            s7 = "src/test/java/" + m.leafTarget.pkgPath() + "/" + m.leafTarget.cls(m.leafTargetFile) + "Test.java";
        } else {
            write(out.resolve("pom.xml"), parentPom(m));
            for (Unit u : m.units) {
                Path mod = out.resolve(u.name);
                write(mod.resolve("build.gradle.kts"), gradleDependencies(List.of(u), false));
                write(mod.resolve("pom.xml"), modulePom(m, u));
                writeSources(mod, u);
                write(mod.resolve("src/main/resources/" + u.pkgPath() + "/module.properties"),
                        "unit=" + u.name + "\nlayer=" + u.layer + "\nfiles=" + u.mainFiles + "\n");
            }
            s4 = m.leafTarget.name + "/src/main/java/" + m.leafTarget.pkgPath() + "/" + m.leafTarget.cls(m.leafTargetFile) + ".java";
            s5 = m.coreTarget.name + "/src/main/java/" + m.coreTarget.pkgPath() + "/" + m.coreTarget.facade() + ".java";
            s7 = m.leafTarget.name + "/src/test/java/" + m.leafTarget.pkgPath() + "/" + m.leafTarget.cls(m.leafTargetFile) + "Test.java";
        }
        write(out.resolve("model.tsv"), modelTsv(m, s4, s5, s7));
        write(scenariosRoot.resolve(shape.name()).resolve(shape.name() + ".scenarios"), scenarios(m, s4, s5, s7));
        int files = m.units.stream().mapToInt(u -> u.mainFiles).sum();
        System.out.printf(Locale.ROOT, "%-9s units=%d depth=%d main=%d test=%d core-target=%s (%d direct / %d transitive dependents) leaf-target=%s%n",
                shape.name(), m.units.size(), shape.layers().length, files, files, m.coreTarget.name, m.coreTarget.dependents.size(),
                transitiveDependents(m.coreTarget), m.leafTarget.name);
    }

    static void writeSources(Path moduleDir, Unit u) throws IOException {
        for (FileSpec f : u.files) {
            write(moduleDir.resolve("src/main/java/" + u.pkgPath() + "/" + u.cls(f) + ".java"), javaFile(u, f));
            write(moduleDir.resolve("src/test/java/" + u.pkgPath() + "/" + u.cls(f) + "Test.java"), javaTest(u, f));
        }
    }

    static void write(Path p, String content) throws IOException {
        Files.createDirectories(p.getParent());
        Files.writeString(p, content, StandardCharsets.UTF_8);
    }

    static void deleteTree(Path p) throws IOException {
        if (!Files.exists(p)) return;
        try (Stream<Path> s = Files.walk(p)) {
            for (Path x : s.sorted(Comparator.reverseOrder()).toList()) Files.delete(x);
        }
    }

    static String indent(String s, int n) {
        String pad = " ".repeat(n);
        return s.lines().map(l -> l.isEmpty() ? l : pad + l).collect(Collectors.joining("\n", "", "\n"));
    }

    @SafeVarargs
    static <T> Map<T, T> linkedMap(T... kv) {
        Map<T, T> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) m.put(kv[i], kv[i + 1]);
        return Collections.unmodifiableMap(m);
    }

    public static void main(String[] args) throws IOException {
        long seed = 20261207L;
        Path out = Path.of("projects/generated");
        Path scenarios = Path.of("scenarios/generated");
        Path template = Path.of("generator/wrapper-template");
        List<String> names = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--seed" -> seed = Long.parseLong(args[++i]);
                case "--out" -> out = Path.of(args[++i]);
                case "--scenarios" -> scenarios = Path.of(args[++i]);
                case "--template" -> template = Path.of(args[++i]);
                case "--counts" -> COUNTS_FILE = Path.of(args[++i]);
                case "all" -> SHAPES.forEach(s -> names.add(s.name()));
                default -> names.add(args[i]);
            }
        }
        if (names.isEmpty()) {
            System.err.println("usage: java generator/Generator.java [--seed N] [--out DIR] [--scenarios DIR] [--template DIR] [--counts CSV] (all | "
                    + SHAPES.stream().map(Shape::name).collect(Collectors.joining(" | ")) + ")...");
            System.exit(2);
        }
        if (!Files.isRegularFile(template.resolve("gradle/wrapper/gradle-wrapper.jar"))) {
            throw new UncheckedIOException(new IOException("wrapper template not found at " + template.toAbsolutePath() + " (run from the repo root)"));
        }
        loadCounts();
        for (String n : names) {
            Shape s = SHAPES.stream().filter(x -> x.name().equals(n)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("unknown shape " + n));
            generate(s, seed, out, scenarios, template);
        }
    }
}
