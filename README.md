# Gradle vs Maven on GitHub Actions

This repository measures how long Gradle and Maven take to build the same projects on GitHub-hosted runners. It is the
CI part of a larger Gradle vs Maven benchmark. It covers clean builds, no-op and incremental builds, the local build
cache and a cold first build.

Everything runs from one manually triggered workflow. Nothing runs on push.

## What's measured

**Projects**

| Project | What it is |
|---|---|
| `spring-petclinic` | Spring PetClinic, cloned at a pinned commit (`projects/spring-petclinic.ref`) and patched so both builds do the same work (`configs/spring-petclinic/equivalence.patch`). |
| `medium` | A generated 60-module Java 21 project with identical sources for both builds. `generator/Generator.java` writes it in the job; the job checks the tree against a known digest. |
| `jhipster-sqlfull` | A JHipster 9.5.0 app with 41 entities, generated once with `--build-tool gradle` and once with `--build-tool maven` (`projects/jhipster-sqlfull/`), with patches in `configs/jhipster-sqlfull/`. |

The patches remove quality and release checks (formatters, checkstyle, enforcer and similar) on both sides, and steps
that only one side has (PetClinic's Maven-only git properties and CycloneDX SBOM, JHipster's Gradle-only git
properties). They set the same test JVM heap on both sides and leave compile, test and JAR. JaCoCo is removed on both
sides for JHipster and kept on both sides for PetClinic. The JHipster Gradle patch also removes a generated
`eclipse { sourceSets { … } }` block that adds `compileJava`'s own annotation processor output to the main source set,
which made `compileJava` run on every build, no-op builds included.

**Configurations**

| Config | Command |
|---|---|
| Gradle default | `./gradlew build` |
| Gradle tuned | `./gradlew build --parallel --build-cache --configuration-cache` |
| Maven 4 default | `mvn -B -ntp verify` |
| Maven 4 tuned | `mvn -B -ntp -T 1C verify` with maven-build-cache-extension 1.3.0 (`configs/*/maven-tuned/.mvn/`) |
| Maven 3.9 default | as Maven 4 default |
| Maven 3.9 tuned | as Maven 4 tuned |

Gradle 9.9.3 (each project's wrapper), Maven 4.0.0-rc-3 and Maven 3.9.16, Temurin JDK 21. The build JVM gets `-Xmx2g`
on both sides. A run compares Gradle with one Maven line (input `maven`): each job runs Gradle default, Gradle tuned
and that line's default and tuned configs, so every ratio comes from one VM.
S2 runs the tuned configs with the build cache off. S3–S8 run them with the build cache on.

S8 compares equal end states. Gradle restores every task output from the cache, compiled classes and test results
included. maven-build-cache-extension restores only the JAR by default, so the Maven tuned S8 uses
`ci/maven-build-cache-config-attached.xml`, which also caches `classes`, `test-classes`, `surefire-reports`, `failsafe-reports` and `site` (the JaCoCo report).
S8-jars repeats S8 for Maven tuned with the default config, to show its JARs-only time next to the headline.

**Scenarios**

| # | Before each timed build (untimed) | Timed |
|---|---|---|
| S2 | Stop daemons; delete build output and the project's `.gradle/`. Dependencies are already downloaded; builds run offline. | `build` / `verify` |
| S3 | Stop daemons. Nothing is deleted: the build runs on top of the previous build's output. | `build` / `verify` |
| S4 | As S3, then a non-ABI change (a new private method) to a class few other files use. | `build` / `verify` |
| S5 | As S3, then a non-ABI change to the class the most other files use. | `build` / `verify` |
| S6 | As S3, then an ABI change (a new public method) to that same class. | `build` / `verify` |
| S7 | As S3, then a non-ABI change to the S4 class's test. | `build` / `verify` |
| S8 | One fill build populates the local build cache. Before each timed build: stop daemons; delete build output and `.gradle/`. The build cache, the Gradle user home and the local Maven repository stay, as a CI cache would restore them. Tuned configs only. | `build` / `verify` |
| S8-jars | As S8, Maven tuned only, with the extension's default cache config. | `verify` |
| S3–S7 warm | As S3–S7, tuned configs only, but the daemon stays up: Gradle's daemon, and mvnd 2.0.0-rc-3 (which embeds Maven 4.0.0-rc-3) or mvnd 1.0.6 (Maven 3.9) for Maven. | `build` / `verify` |
| S9 | Stop daemons; empty the Gradle user home (except the Gradle distribution), the local Maven repository and the Maven build cache. | `build` / `verify`, downloading dependencies |

S2–S9 run every timed build in a fresh process with daemons stopped, as on a CI agent. S3–S7 also run warm for the
tuned configs, as on a developer machine: per config, the warm cells run one after another with the daemon up, then
the daemon stops, so only one daemon is alive at a time. In S2, S8 and S9 the project's `.gradle/` is deleted,
so the Gradle tuned builds store a configuration cache entry and never reuse it; in S3–S7 they reuse it. The S4–S7
changes are made by `ci/mutate.py`, a different change before every build, and undone after each scenario.

**Jobs.** One job per project and repeat, on its own `ubuntu-24.04` runner. Each job runs all four configs one after
another on the same VM, so they share hardware; the starting config rotates with the repeat number. Per job and
config: S2–S7 each have 1 warm-up and 3 measured builds, warm S3–S7 2 warm-ups (6 for the first warm cell, on a fresh daemon) and 3 measured builds, S8 has 1 fill and 3 measured builds, S9 has 2 measured builds. Each
config has its own work copy, Gradle user home, local Maven repository and build cache. The job fails if any build
fails, or if the Gradle and Maven builds of a pair (default/default, tuned/tuned) run a different number of tests per
test class after S2.

Timing uses [hyperfine](https://github.com/sharkdp/hyperfine). Each job also records the runner's CPU, core count,
memory, disk, image version and tool versions, and the start and end time of every build.

## Running it

Actions → **benchmark** → **Run workflow**. Inputs:

| Input | Default | |
|---|---|---|
| `projects` | `spring-petclinic,medium,jhipster-sqlfull` | comma-separated |
| `repeats` | `5` | jobs per project |
| `scenarios` | `s2,s3,s4,s5,s6,s7,s8,s9` | comma-separated |
| `maven` | `4` | `4` (Maven 4.0.0-rc-3, mvnd 2.0.0-rc-3) or `3.9` (Maven 3.9.16, mvnd 1.0.6) |

Each job uploads a `results-<project>-<repeat>` artifact with hyperfine JSON, build logs and the runner record. A final
job combines them into `results.csv` (one row per measured build) and `summary.md`, uploads both as the `summary`
artifact and shows `summary.md` on the run page. `summary.md` leads with the Gradle/Maven ratio within each job, which
holds across runners. Absolute times (median and min–max) follow per project, scenario, config and runner CPU model:
GitHub assigns runners with different CPUs, and their times differ by about 25 %, so they are never pooled.

To run one project locally (Linux x86_64 or macOS, JDK 21 in `JAVA_HOME`):

```bash
ci/setup-tools.sh
ci/run-project.sh spring-petclinic 1
python3 ci/summarize.py results
```

`SCENARIOS=s2` limits the scenarios and `RUNS=1` sets every measured count to 1 for a quick check. Tools go to
`work/tools`, work copies and caches to `$TMPDIR/bench-work` (set `BENCH_WORK` to change it; it must be outside any Git
repository), results to `results/`.

## Layout

```
.github/workflows/benchmark.yml   the workflow
ci/setup-tools.sh                 Maven, mvnd and hyperfine, checksums verified; checks the JDK
ci/run-project.sh                 one job: work copies, priming, S2, equivalence guard, S3-S7, warm S3-S7, S8, S9
ci/prepare-build.sh               the untimed step before each build
ci/mutate.py                      the source change before each S4-S7 build
ci/maven-build-cache-config-attached.xml   Maven tuned cache config for S8 (outputs attached)
ci/env-record.sh                  runner and tool record
ci/equivalence-guard.sh           test counts per class, Gradle vs Maven
ci/summarize.py                   results.csv and summary.md
generator/                        generator for `medium`, its inputs and the expected tree digest
projects/                         PetClinic reference and the vendored JHipster apps
configs/                          equivalence patches and the tuned Maven .mvn overlay
```

## License

Apache License 2.0, see [LICENSE](LICENSE).

Third-party code in this repository or fetched by the workflow keeps its own license:

- Spring PetClinic is licensed under Apache-2.0. The workflow clones it; the patch in `configs/spring-petclinic/`
  applies to it.
- The apps in `projects/jhipster-sqlfull/` are output of the JHipster generator, licensed under Apache-2.0.
