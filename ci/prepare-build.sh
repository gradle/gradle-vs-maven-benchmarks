#!/usr/bin/env bash
# hyperfine --prepare / --conclude step of one cell (untimed). Called by run-project.sh, which sets:
#   CELL_TOOL gradle|maven, CELL_SCENARIO s2..s9, CELL_DIR (work copy), CELL_LOG, CELL_TIMES,
#   GRADLE_USER_HOME (Gradle), CELL_M2_REPO and CELL_MVN_CACHE (Maven), CELL_MUTATION ("<abi|nonabi> <file>" or empty).
# prepare:  stop daemons, then reset what the scenario resets (CI_PLAN.md "Scenarios on CI"):
#   s2, s8  delete build output (build/ or target/) and, for Gradle, the project's .gradle/ and .kotlin/
#           (no configuration cache entry survives, as on a fresh checkout). Dependency caches and the build cache stay.
#   s9      as s2, plus: empty the Gradle user home except the wrapper distribution, the local Maven repository and the
#           Maven build cache.
#   s3-s7   delete nothing: the build continues from the previous build's output (no-op and incremental builds).
#           S4-S7 then change the file in CELL_MUTATION (ci/mutate.py), differently each build.
#   s3-warm .. s7-warm  as s3-s7, but the daemon stays up.
#   Then log the start time.
# conclude: log the end time.
set -euo pipefail
ts() { perl -MTime::HiRes=time -e 'printf "%.3f\n", time'; }

if [[ "$1" == conclude ]]; then
  printf 'end\t%s\n' "$(ts)" >> "$CELL_TIMES"
  exit 0
fi

cd "$CELL_DIR"
exec 2>>"$CELL_LOG"   # hyperfine hides prepare output; keep errors in the cell log
# Deletions right after a daemon stop can race with its last writes; retry a few times before failing the cell.
retry() { local i; for i in 1 2 3 4 5; do "$@" && return 0; echo "prepare: attempt $i failed: $*" >&2; sleep 2; done; return 1; }
case "$CELL_SCENARIO" in s3|s4|s5|s6|s7|s3-warm|s4-warm|s5-warm|s6-warm|s7-warm) incremental=1 ;; *) incremental=0 ;; esac
if (( incremental )); then
  if [[ "$CELL_TOOL" == gradle && "$CELL_SCENARIO" != *-warm ]]; then ./gradlew --stop -q >/dev/null 2>&1 || true; fi
  # shellcheck disable=SC2086  # CELL_MUTATION is "<kind> <file>"
  if [[ -n "${CELL_MUTATION:-}" ]]; then python3 -I "$(dirname "$0")/mutate.py" $CELL_MUTATION; fi
elif [[ "$CELL_TOOL" == gradle ]]; then
  ./gradlew --stop -q >/dev/null 2>&1 || true
  retry find . -type d \( -name build -o -name .gradle -o -name .kotlin \) -prune -exec rm -rf {} +
  if [[ "$CELL_SCENARIO" == s9 ]]; then
    retry find "$GRADLE_USER_HOME" -mindepth 1 -maxdepth 1 ! -name wrapper -exec rm -rf {} +
  fi
else
  retry find . -type d -name target -prune -exec rm -rf {} +
  if [[ "$CELL_SCENARIO" == s9 ]]; then
    retry rm -rf "$CELL_M2_REPO"
    [[ -z "${CELL_MVN_CACHE:-}" ]] || retry rm -rf "$CELL_MVN_CACHE"
  fi
fi
printf '\n===== build start %s\n' "$(date -u +%Y-%m-%dT%H:%M:%SZ)" >> "$CELL_LOG"
printf 'start\t%s\n' "$(ts)" >> "$CELL_TIMES"
