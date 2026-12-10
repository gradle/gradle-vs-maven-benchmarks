#!/usr/bin/env bash
# Records the host and tool versions of a job.
# Usage: ci/env-record.sh start|end <out-dir>
#   start: writes <out-dir>/env.txt (raw command output) and <out-dir>/env.properties (key=value, read by summarize.py)
#   end:   appends end_utc to env.properties and the end-of-job memory and disk state to env.txt
# Linux (CI) uses lscpu, free, df and /etc/os-release; macOS falls back to sysctl and vm_stat.
set -uo pipefail
PHASE="$1"; OUT="$2"
mkdir -p "$OUT"
TXT="$OUT/env.txt"; KV="$OUT/env.properties"
now() { date -u +%Y-%m-%dT%H:%M:%SZ; }
kv() { printf '%s=%s\n' "$1" "$(printf '%s' "$2" | tr '\n=' '  ')" >> "$KV"; }
section() { { echo; echo "== $1"; shift; "$@" 2>&1; } >> "$TXT"; }
OS="$(uname -s)"

if [[ "$PHASE" == end ]]; then
  kv end_utc "$(now)"
  if [[ "$OS" == Linux ]]; then section "free -m (end)" free -m; else section "vm_stat (end)" vm_stat; fi
  section "df -h (end)" df -h "$OUT"
  exit 0
fi

: > "$TXT"; : > "$KV"
kv start_utc "$(now)"
kv project "${BENCH_PROJECT:-}"
kv repeat "${BENCH_REPEAT:-}"
kv os "$OS"
kv kernel "$(uname -r)"
kv arch "$(uname -m)"
kv nproc "$(getconf _NPROCESSORS_ONLN)"
if [[ "$OS" == Linux ]]; then
  kv cpu_model "$(lscpu | sed -n 's/^Model name: *//p' | head -1)"
  kv mem_total_mb "$(free -m | awk '/^Mem:/{print $2}')"
  kv os_release "$(. /etc/os-release && echo "$PRETTY_NAME")"
  section lscpu lscpu
  section "free -m" free -m
  section "/etc/os-release" cat /etc/os-release
else
  kv cpu_model "$(sysctl -n machdep.cpu.brand_string)"
  kv mem_total_mb "$(( $(sysctl -n hw.memsize) / 1048576 ))"
  kv os_release "$(sw_vers -productName) $(sw_vers -productVersion)"
  section "sysctl hw" sysctl hw.model hw.ncpu hw.physicalcpu hw.logicalcpu hw.memsize machdep.cpu.brand_string
  section vm_stat vm_stat
  section sw_vers sw_vers
fi
kv disk_free_mb "$(df -Pm "$OUT" | awk 'NR==2{print $4}')"
section "df -h" df -h
section "uname -a" uname -a
# Hosted runner metadata (set by the runner image).
kv runner_image_os "${ImageOS:-}"
kv runner_image_version "${ImageVersion:-}"
kv runner_name "${RUNNER_NAME:-}"
kv runner_environment "${RUNNER_ENVIRONMENT:-}"
kv github_run_id "${GITHUB_RUN_ID:-}"
kv github_run_attempt "${GITHUB_RUN_ATTEMPT:-}"
kv github_sha "${GITHUB_SHA:-}"
# Tools.
kv java_version "$("$JAVA_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.runtime.version = /{print $2}')"
kv java_vendor "$("$JAVA_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.vendor = /{print $2}')"
kv maven_version "$("$MAVEN_HOME/bin/mvn" -v 2>/dev/null | head -1)"
if [[ -n "${MVND:-}" ]]; then   # --version starts a daemon; stop it so none runs before the builds
  kv mvnd_version "$("$MVND" --version 2>/dev/null | grep -m1 -i mvnd)"; "$MVND" --stop >/dev/null 2>&1 || true
fi
kv hyperfine_version "$("$HYPERFINE" --version)"
kv gradle_version "${BENCH_GRADLE_VERSION:-}"
section "java -version" "$JAVA_HOME/bin/java" -version
section "mvn -v" "$MAVEN_HOME/bin/mvn" -v
section "git --version" git --version
section "python3 --version" python3 --version
exit 0
