#!/usr/bin/env bash
# Runs the CI benchmark for one project on this machine: four configurations, scenarios S2-S9 (CI_PLAN.md).
# Usage: ci/run-project.sh <project> <repeat>
#   project: spring-petclinic | medium | jhipster-sqlfull
# S3-S7 also run warm for the tuned configs (cells s3-warm .. s7-warm): the Gradle daemon and the mvnd daemon stay up
# across those cells, as on a developer machine.
#   repeat:  1-based job index; it rotates the configuration order (repeat 1: 1-4, repeat 2: 2-4,1, ...)
# Environment (all optional):
#   SCENARIOS      comma-separated subset of s2,s3,s4,s5,s6,s7,s8,s9 (default: all)
#   RUNS           measured builds per cell for every scenario, for quick local checks (default: S2-S8 3, S9 2)
#   MAVEN_LINE     4 (default): Maven 4.0.0-rc-3 and mvnd 2.0.0-rc-3, configs maven4-*;
#                  3: Maven 3.9.16 and mvnd 1.0.6, configs maven39-*. Gradle runs the same in both.
#   BENCH_TOOLS    tools installed by ci/setup-tools.sh (default: work/tools)
#   BENCH_WORK     work copies, user homes and caches (default: $RUNNER_TEMP/bench-work, else $TMPDIR/bench-work).
#                  Must be outside any Git repository: PetClinic's Maven build runs git-commit-id-maven-plugin, which
#                  would read the enclosing repository (the local harness's work copies are outside Git too).
#   BENCH_RESULTS  results (default: results); this job writes <BENCH_RESULTS>/<project>/repeat-<repeat>/
# Needs JAVA_HOME pointing to JDK 21. Exits non-zero if any build fails or the equivalence guard fails.
set -euo pipefail
REPO="$(cd "$(dirname "$0")/.." && pwd)"
CI="$REPO/ci"
PROJECT="${1:?usage: ci/run-project.sh <project> <repeat>}"
REPEAT="${2:?usage: ci/run-project.sh <project> <repeat>}"
case "$PROJECT" in spring-petclinic|medium|jhipster-sqlfull) ;; *) echo "unknown project $PROJECT" >&2; exit 2 ;; esac
[[ "$REPEAT" =~ ^[1-9][0-9]*$ ]] || { echo "repeat must be a positive integer" >&2; exit 2; }
SCENARIOS="${SCENARIOS:-s2,s3,s4,s5,s6,s7,s8,s9}"
for s in ${SCENARIOS//,/ }; do case "$s" in s2|s3|s4|s5|s6|s7|s8|s9) ;; *) echo "unknown scenario $s" >&2; exit 2 ;; esac; done
has() { [[ ",$SCENARIOS," == *",$1,"* ]]; }

# Counts per job (CI_PLAN.md "Job design"): S2-S7 1 warm-up + 3 measured; warm S3-S7 2 warm-ups + 3 measured, 6 for
# the first warm cell of a config (a fresh daemon needs more builds to warm up its JIT);
# S8 1 fill + 3 measured; S9 2 measured.
S2_WARMUPS=1; S2_RUNS="${RUNS:-3}"
WARM_WARMUPS=2; WARM_FIRST_WARMUPS=6
S8_FILLS=1;   S8_RUNS="${RUNS:-3}"
S9_RUNS="${RUNS:-2}"

BENCH_TOOLS="${BENCH_TOOLS:-$REPO/work/tools}"
WORK="${BENCH_WORK:-${RUNNER_TEMP:-${TMPDIR:-/tmp}}/bench-work}/$PROJECT"
mkdir -p "$WORK"; WORK="$(cd "$WORK" && pwd -P)"
if git -C "$WORK" rev-parse --git-dir >/dev/null 2>&1; then echo "BENCH_WORK must be outside any Git repository: $WORK" >&2; exit 1; fi
OUT="${BENCH_RESULTS:-$REPO/results}/$PROJECT/repeat-$REPEAT"
case "${MAVEN_LINE:-4}" in
  4) ML=maven4;  export MAVEN_HOME="$BENCH_TOOLS/apache-maven-4.0.0-rc-3" MVND="$BENCH_TOOLS/mvnd/bin/mvnd" ;;
  3) ML=maven39; export MAVEN_HOME="$BENCH_TOOLS/apache-maven-3.9.16"    MVND="$BENCH_TOOLS/mvnd1/bin/mvnd" ;;
  *) echo "MAVEN_LINE must be 4 or 3" >&2; exit 2 ;;
esac
MVN="$MAVEN_HOME/bin/mvn"
export HYPERFINE="$BENCH_TOOLS/bin/hyperfine"
HEAP="-Xmx2g"   # build JVM heap on every side: org.gradle.jvmargs and MAVEN_OPTS
[[ -x "$MVN" && -x "$MVND" && -x "$HYPERFINE" ]] || { echo "tools missing in $BENCH_TOOLS; run ci/setup-tools.sh" >&2; exit 1; }
[[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]] || { echo "JAVA_HOME must point to a JDK 21" >&2; exit 1; }
export JAVA_HOME PATH="$JAVA_HOME/bin:$PATH"
# Maven user settings would leak mirrors or repositories into the Maven builds (Gradle gets an isolated user home).
if [[ -e "$HOME/.m2/settings.xml" ]]; then
  if [[ "${GITHUB_ACTIONS:-}" == true ]]; then echo "~/.m2/settings.xml exists; refusing to run" >&2; exit 1; fi
  echo "warning: ~/.m2/settings.xml exists and applies to the Maven builds" >&2
fi

CONFIGS=(gradle-default gradle-tuned "$ML-default" "$ML-tuned")
start=$(( (REPEAT - 1) % ${#CONFIGS[@]} ))
ORDER=("${CONFIGS[@]:start}" "${CONFIGS[@]:0:start}")

rm -rf "$OUT"; mkdir -p "$OUT/cells" "$OUT/prime"
export BENCH_PROJECT="$PROJECT" BENCH_REPEAT="$REPEAT"
log() { echo "[$(date -u +%H:%M:%S)] $*"; }

# ---------- sources ----------
SRC="$WORK/source"
prepare_source() {
  case "$PROJECT" in
    spring-petclinic)
      local url sha
      url="$(sed -n 's/^url=//p' "$REPO/projects/spring-petclinic.ref")"
      sha="$(sed -n 's/^sha=//p' "$REPO/projects/spring-petclinic.ref")"
      if [[ "$(git -C "$SRC" rev-parse HEAD 2>/dev/null)" != "$sha" ]]; then
        rm -rf "$SRC"; mkdir -p "$SRC"
        git -C "$SRC" init -q
        git -C "$SRC" fetch -q --depth 1 "$url" "$sha"
        git -C "$SRC" checkout -q FETCH_HEAD
      fi
      [[ -z "$(git -C "$SRC" status --porcelain)" ]] || { echo "PetClinic checkout is not clean" >&2; exit 1; }
      ;;
    medium)
      # Generated in the job; the digest must match the tree the local benchmark used.
      rm -rf "$WORK/generated"
      (cd "$REPO" && java generator/Generator.java --out "$WORK/generated" --scenarios "$WORK/generated-scenarios" \
         --template generator/wrapper-template --counts generator/iteration-counts.csv medium) > "$OUT/prime/generate.log" 2>&1
      SRC="$WORK/generated/medium"
      local want got
      want="$(cut -d' ' -f1 "$REPO/generator/medium.sha256")"
      got="$(cd "$SRC" && find . -type d \( -name build -o -name target -o -name .gradle -o -name .kotlin \) -prune \
        -o -type f -print0 | LC_ALL=C sort -z | xargs -0 shasum -a 256 | shasum -a 256 | cut -d' ' -f1)"
      echo "medium tree digest: $got (expected $want)" | tee -a "$OUT/prime/generate.log"
      [[ "$got" == "$want" ]] || { echo "generated medium differs from the reference tree" >&2; exit 1; }
      ;;
    jhipster-sqlfull) SRC="$REPO/projects/jhipster-sqlfull" ;;
  esac
}

# Files S4-S7 change, relative to the work copy (the same files as the local scenario files): S4 a class few files
# use (non-ABI change); S5 the class most files use (non-ABI), S6 the same class (ABI); S7 the S4 class's test (non-ABI).
case "$PROJECT" in
  spring-petclinic)
    S4_FILE=src/main/java/org/springframework/samples/petclinic/owner/VisitController.java
    S5_FILE=src/main/java/org/springframework/samples/petclinic/owner/Pet.java
    S7_FILE=src/test/java/org/springframework/samples/petclinic/owner/VisitControllerTests.java ;;
  medium)
    S4_FILE=app5-003/src/main/java/org/example/bench/app5/m003/App5M003Service3.java
    S5_FILE=core0-003/src/main/java/org/example/bench/core0/m003/Core0M003Facade.java
    S7_FILE=app5-003/src/test/java/org/example/bench/app5/m003/App5M003Service3Test.java ;;
  jhipster-sqlfull)
    S4_FILE=src/main/java/com/mycompany/myapp/service/criteria/FieldTestServiceClassAndJpaFilteringEntityCriteria.java
    S5_FILE=src/main/java/com/mycompany/myapp/web/rest/errors/BadRequestAlertException.java
    S7_FILE=src/test/java/com/mycompany/myapp/service/criteria/FieldTestServiceClassAndJpaFilteringEntityCriteriaTest.java ;;
esac
mutation_for() { # <scenario> -> "<abi|nonabi> <file>", empty for scenarios without a source change
  case "${1%-warm}" in s4) echo "nonabi $S4_FILE" ;; s5) echo "nonabi $S5_FILE" ;; s6) echo "abi $S5_FILE" ;; s7) echo "nonabi $S7_FILE" ;; esac
}

# Same steps as the local harness's work copy preparation: copy without build output, apply the equivalence patches,
# add the tuned Maven .mvn overlay. Maven copies drop mvnw: the pinned Maven install is called directly.
prepare_workcopy() {
  local cfg="$1" tool="${1%%-*}" dir="$WORK/$1" src="$SRC" cfgdir
  tool="${tool%%[0-9]*}"   # gradle | maven
  [[ "$PROJECT" == jhipster-sqlfull ]] && src="$SRC/$tool"
  cfgdir="$REPO/configs/$PROJECT"; [[ "$PROJECT" == medium ]] && cfgdir="$REPO/configs/generated"
  rm -rf "$dir"; mkdir -p "$dir/project"
  local excludes=(--exclude .git --exclude build --exclude target --exclude .gradle --exclude .kotlin --exclude node_modules)
  [[ "$tool" == maven ]] && excludes+=(--exclude /mvnw --exclude /mvnw.cmd)
  rsync -a "${excludes[@]}" "$src/" "$dir/project/"
  if [[ -f "$cfgdir/equivalence.patch" ]]; then (cd "$dir/project" && patch -p1 -s -N < "$cfgdir/equivalence.patch"); fi
  if [[ -f "$cfgdir/equivalence-$tool.patch" ]]; then (cd "$dir/project" && patch -p1 -s -N < "$cfgdir/equivalence-$tool.patch"); fi
  [[ "$cfg" == maven*-tuned ]] && rsync -a "$cfgdir/maven-tuned/" "$dir/project/"
  return 0
}

# ---------- commands ----------
# Build command of a cell, as run by hyperfine. Flags as in the local scenario files; S9 builds online.
# "prime" is the S2 command without the offline flag. Warm cells (s3-warm .. s7-warm, tuned only): Gradle runs the same
# command (its daemon stays up); Maven runs mvnd with the tuned flags.
cmd_for() { # <config> <s2..s9|prime>
  local cfg="$1" scen="$2" dir="$WORK/$1" offline=1 c
  [[ "$scen" == s9 || "$scen" == prime ]] && offline=0
  case "$cfg" in
    gradle-*)
      c="./gradlew"
      (( offline )) && c+=" --offline"
      c+=" -Dorg.gradle.jvmargs=$HEAP"
      if [[ "$cfg" == gradle-tuned ]]; then
        c+=" --configuration-cache --parallel"
        if [[ "$scen" == s2 || "$scen" == prime ]]; then c+=" --no-build-cache"; else c+=" --build-cache"; fi
      fi
      c+=" build" ;;
    maven*-*)
      if [[ "$scen" == *-warm ]]; then c="$MVND -B -Dmvnd.maxHeapSize=${HEAP#-Xmx}"; else c="$MVN -B"; fi
      (( offline )) && c+=" -o"
      c+=" -ntp"
      [[ "$cfg" == maven*-tuned ]] && c+=" -T 1C"
      c+=" -Dmaven.repo.local=$dir/m2-repository"
      if [[ "$cfg" == maven*-tuned ]]; then
        c+=" -Dmaven.build.cache.location=$dir/maven-build-cache"
        [[ "$scen" == s2 || "$scen" == prime ]] && c+=" -Dmaven.build.cache.enabled=false"
      fi
      c+=" verify" ;;
  esac
  echo "$c"
}

# Per-config environment: isolated Gradle user home (its build cache included) or local Maven repository.
cell_env() { # <config>
  local dir="$WORK/$1"
  case "$1" in
    gradle-*) export CELL_TOOL=gradle GRADLE_USER_HOME="$dir/gradle-user-home"; unset MAVEN_OPTS CELL_M2_REPO CELL_MVN_CACHE ;;
    maven*-*) export CELL_TOOL=maven MAVEN_OPTS="$HEAP" CELL_M2_REPO="$dir/m2-repository"
              if [[ "$1" == maven*-tuned ]]; then export CELL_MVN_CACHE="$dir/maven-build-cache"; else unset CELL_MVN_CACHE; fi
              unset GRADLE_USER_HOME ;;
  esac
  export CELL_DIR="$dir/project"
}

stop_daemons() { # <config>
  if [[ "$1" == gradle-* ]]; then (cd "$WORK/$1/project" && GRADLE_USER_HOME="$WORK/$1/gradle-user-home" ./gradlew --stop -q) >/dev/null 2>&1 || true; fi
  if [[ "$1" == maven*-tuned ]]; then "$MVND" --stop >/dev/null 2>&1 || true; fi
}

# Untimed: dependencies for the offline S2/S8 builds, and the Gradle distribution for every scenario.
prime() { # <config>
  local cfg="$1" logf="$OUT/prime/$1.log"
  cell_env "$cfg"
  if [[ "$cfg" == gradle-* ]]; then
    (cd "$CELL_DIR" && ./gradlew --version) > "$logf" 2>&1
  fi
  if has s2 || has s8; then
    log "prime $cfg: $(cmd_for "$cfg" prime)"
    # Up to 4 attempts, 1, 2 and 4 minutes apart: the prime is untimed, and a short repository outage (the Gradle plugin
    # portal failed for ~10 s in run 48720995956) shouldn't end the job.
    local attempt
    for attempt in 1 2 3 4; do
      (cd "$CELL_DIR" && eval "$(cmd_for "$cfg" prime)") >> "$logf" 2>&1 && break
      (( attempt < 4 )) || { tail -50 "$logf"; echo "prime build failed: $cfg" >&2; exit 1; }
      log "prime $cfg: attempt $attempt failed, retrying in $(( 60 << (attempt - 1) )) s"; stop_daemons "$cfg"
      sleep $(( 60 << (attempt - 1) ))
    done
    stop_daemons "$cfg"
  fi
}

# One hyperfine cell: <scenario> <config> <warm-ups> <runs>
# hyperfine 2 runs commands without a shell by default; --shell=default uses sh (its startup time is subtracted) so
# the build output can go to the cell log.
cell() {
  local scen="$1" cfg="$2" warmups="$3" runs="$4" cdir cmd
  cdir="$OUT/cells/$scen-$cfg"; mkdir -p "$cdir"
  cell_env "$cfg"
  export CELL_SCENARIO="$scen" CELL_LOG="$cdir/build.log" CELL_TIMES="$cdir/times.tsv"
  CELL_MUTATION="$(mutation_for "$scen")"; export CELL_MUTATION
  : > "$CELL_LOG"; : > "$CELL_TIMES"
  local mfile=""
  if [[ -n "$CELL_MUTATION" ]]; then
    mfile="$CELL_DIR/${CELL_MUTATION#* }"
    [[ -f "$mfile" ]] || { echo "file to change for $scen missing: $mfile" >&2; exit 1; }
    cp "$mfile" "$cdir/changed-file.orig"
  fi
  cmd="$(cmd_for "$cfg" "$scen")"
  printf 'project=%s\nrepeat=%s\nscenario=%s\nconfig=%s\nwarmups=%s\nruns=%s\ncommand=%s\n' \
    "$PROJECT" "$REPEAT" "$scen" "$cfg" "$warmups" "$runs" "$cmd" > "$cdir/cell.properties"
  printf '%s\t%s\t%s\n' "$scen" "$cfg" "$cmd" >> "$OUT/commands.tsv"
  log "$scen $cfg: $warmups untimed + $runs timed: $cmd"
  if ! (cd "$CELL_DIR" && "$HYPERFINE" --shell=default --style basic --warmup "$warmups" --runs "$runs" \
          --prepare "bash $(printf %q "$CI/prepare-build.sh") prepare" \
          --conclude "bash $(printf %q "$CI/prepare-build.sh") conclude" \
          --export-json "$cdir/hyperfine.json" --command-name "$scen $cfg" \
          "$cmd >> $(printf %q "$CELL_LOG") 2>&1"); then
    tail -80 "$CELL_LOG"; echo "build failed: $scen $cfg (log: $CELL_LOG)" >&2; stop_daemons "$cfg"; exit 1
  fi
  [[ "$scen" == *-warm ]] || stop_daemons "$cfg"   # warm cells keep the daemon for the next warm cell
  # Put the changed file back; the next scenario's warm-up rebuilds from the original source.
  if [[ -n "$mfile" ]]; then cp "$cdir/changed-file.orig" "$mfile"; fi
  return 0
}

# ---------- job ----------
prepare_source
BENCH_GRADLE_VERSION="$(sed -n 's#.*/gradle-\(.*\)-bin.zip#\1#p' "$( [[ "$PROJECT" == jhipster-sqlfull ]] && echo "$SRC/gradle" || echo "$SRC")/gradle/wrapper/gradle-wrapper.properties")"
export BENCH_GRADLE_VERSION
bash "$CI/env-record.sh" start "$OUT"
trap 'bash "$CI/env-record.sh" end "$OUT"' EXIT
log "project $PROJECT, repeat $REPEAT, order: ${ORDER[*]}, scenarios: $SCENARIOS"
echo "${ORDER[*]}" > "$OUT/config-order.txt"

for cfg in "${ORDER[@]}"; do prepare_workcopy "$cfg"; prime "$cfg"; done

if has s2; then
  for cfg in "${ORDER[@]}"; do cell s2 "$cfg" "$S2_WARMUPS" "$S2_RUNS"; done
  guard_rc=0
  for pair in default tuned; do
    bash "$CI/equivalence-guard.sh" "$WORK/gradle-$pair/project" "$WORK/$ML-$pair/project" \
      > "$OUT/equivalence-$pair.txt" 2>&1 || guard_rc=1
    log "equivalence $pair: $(tail -1 "$OUT/equivalence-$pair.txt")"
  done
  (( guard_rc == 0 )) || { cat "$OUT"/equivalence-*.txt; echo "equivalence guard failed" >&2; exit 1; }
fi

# S3-S7 continue from the output S2 left. Each cell's warm-up brings the build up to date for that cell's flags.
for scen in s3 s4 s5 s6 s7; do
  has "$scen" || continue
  for cfg in "${ORDER[@]}"; do cell "$scen" "$cfg" "$S2_WARMUPS" "$S2_RUNS"; done
done

# Warm S3-S7: per tuned config, all warm cells in a row with its daemon up, then stop it (one daemon alive at a time).
for cfg in "${ORDER[@]}"; do
  [[ "$cfg" == *-tuned ]] || continue
  warmups="$WARM_FIRST_WARMUPS"
  for scen in s3 s4 s5 s6 s7; do
    has "$scen" || continue
    cell "$scen-warm" "$cfg" "$warmups" "$S2_RUNS"
    warmups="$WARM_WARMUPS"
  done
  stop_daemons "$cfg"
done

if has s8; then
  for cfg in "${ORDER[@]}"; do
    [[ "$cfg" == *-tuned ]] || continue
    # Start from an empty build cache; the fill build (untimed) populates it.
    rm -rf "$WORK/$cfg/gradle-user-home/caches/build-cache-1" "$WORK/$cfg/maven-build-cache"
    if [[ "$cfg" == maven*-tuned ]]; then
      # S8 (headline): Maven also caches classes, test classes and test reports, so both tools end in the same state.
      # S8-jars: the default cache config, which restores only the JARs (README "Scenarios").
      mcfg="$WORK/$cfg/project/.mvn/maven-build-cache-config.xml"
      cp "$mcfg" "$WORK/$cfg/cache-config-default.xml"
      cp "$CI/maven-build-cache-config-attached.xml" "$mcfg"
      cell s8 "$cfg" "$S8_FILLS" "$S8_RUNS"
      cp "$WORK/$cfg/cache-config-default.xml" "$mcfg"
      rm -rf "$WORK/$cfg/maven-build-cache"
      cell s8-jars "$cfg" "$S8_FILLS" "$S8_RUNS"
    else
      cell s8 "$cfg" "$S8_FILLS" "$S8_RUNS"
    fi
  done
fi

if has s9; then
  for cfg in "${ORDER[@]}"; do cell s9 "$cfg" 0 "$S9_RUNS"; done
fi
log "done: $OUT"
