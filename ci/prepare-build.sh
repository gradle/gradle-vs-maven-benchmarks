#!/usr/bin/env bash
# hyperfine --prepare / --conclude step of one cell (untimed). Called by run-project.sh, which sets:
#   CELL_TOOL gradle|maven, CELL_SCENARIO s2|s8|s9, CELL_DIR (work copy), CELL_LOG, CELL_TIMES,
#   GRADLE_USER_HOME (Gradle), CELL_M2_REPO and CELL_MVN_CACHE (Maven).
# prepare:  stop daemons, then reset what the scenario resets (CI_PLAN.md "Scenarios on CI"):
#   s2, s8  delete build output (build/ or target/) and, for Gradle, the project's .gradle/ and .kotlin/
#           (no configuration cache entry survives, as on a fresh checkout). Dependency caches and the build cache stay.
#   s9      as s2, plus: empty the Gradle user home except the wrapper distribution, the local Maven repository and the
#           Maven build cache.
#   Then log the start time.
# conclude: log the end time.
set -euo pipefail
ts() { perl -MTime::HiRes=time -e 'printf "%.3f\n", time'; }

if [[ "$1" == conclude ]]; then
  printf 'end\t%s\n' "$(ts)" >> "$CELL_TIMES"
  exit 0
fi

cd "$CELL_DIR"
if [[ "$CELL_TOOL" == gradle ]]; then
  ./gradlew --stop -q >/dev/null 2>&1 || true
  find . -type d \( -name build -o -name .gradle -o -name .kotlin \) -prune -exec rm -rf {} +
  if [[ "$CELL_SCENARIO" == s9 ]]; then
    find "$GRADLE_USER_HOME" -mindepth 1 -maxdepth 1 ! -name wrapper -exec rm -rf {} +
  fi
else
  find . -type d -name target -prune -exec rm -rf {} +
  if [[ "$CELL_SCENARIO" == s9 ]]; then
    rm -rf "$CELL_M2_REPO"
    [[ -z "${CELL_MVN_CACHE:-}" ]] || rm -rf "$CELL_MVN_CACHE"
  fi
fi
printf '\n===== build start %s\n' "$(date -u +%Y-%m-%dT%H:%M:%SZ)" >> "$CELL_LOG"
printf 'start\t%s\n' "$(ts)" >> "$CELL_TIMES"
