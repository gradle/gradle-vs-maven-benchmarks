#!/usr/bin/env bash
# Installs the pinned tools into $BENCH_TOOLS (default: work/tools) and checks the JDK.
#   JDK 21:            provided by actions/setup-java in the workflow (or JAVA_HOME locally); checked here.
#   Maven 4.0.0-rc-3:  from archive.apache.org, SHA-512 verified.
#   hyperfine 2.0.0:   GitHub release binary, SHA-256 verified.
# Gradle comes from each project's wrapper; run-project.sh downloads the distribution before any timed build.
# Linux x86_64 on CI; macOS (arm64 or x86_64) works for local checks.
set -euo pipefail
REPO="$(cd "$(dirname "$0")/.." && pwd)"
BENCH_TOOLS="${BENCH_TOOLS:-$REPO/work/tools}"
mkdir -p "$BENCH_TOOLS/dl" "$BENCH_TOOLS/bin"

MAVEN_VERSION=4.0.0-rc-3
MAVEN_SHA512=cbc1cd352929685d72d8b64099e92591947ecb65dfcf79db50c6d2ccdbdfd410be257240028bbc7032481b2744465b691f46d596c3b7294f38b9744732aaea63
HYPERFINE_VERSION=2.0.0
JDK_EXPECTED=21.0.13   # Temurin 21.0.13.1+2 on CI (setup-java); the local runs used Homebrew OpenJDK 21.0.13.1

case "$(uname -s)-$(uname -m)" in
  Linux-x86_64)  HF_TARGET=x86_64-unknown-linux-gnu; HF_SHA256=ae2beda2ac99c098427e4f755244552daf20e514422889cca6d44421e2d93c87 ;;
  Darwin-arm64)  HF_TARGET=aarch64-apple-darwin;     HF_SHA256=590b839cfea386b384ce0b42d16daf2910277cf30950656194bb3a5f20dea81e ;;
  Darwin-x86_64) HF_TARGET=x86_64-apple-darwin;      HF_SHA256=8afe204926afefa406ad320cef0672b739e5f676c623fbd6d43d779bacd684e3 ;;
  *) echo "unsupported platform $(uname -s)-$(uname -m)" >&2; exit 1 ;;
esac

# fetch <url> <file> <algorithm 256|512> <expected hex>
fetch() {
  local url="$1" file="$2" alg="$3" want="$4" got
  if [[ ! -f "$file" ]]; then
    curl -fsSL --retry 3 -o "$file.part" "$url"
    mv "$file.part" "$file"
  fi
  got="$(shasum -a "$alg" "$file" | cut -d' ' -f1)"
  if [[ "$got" != "$want" ]]; then
    echo "checksum mismatch for $file: got $got, want $want" >&2
    rm -f "$file"
    exit 1
  fi
}

# JDK
[[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]] || { echo "JAVA_HOME must point to a JDK 21" >&2; exit 1; }
jdk="$("$JAVA_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.version = /{print $2}')"
case "$jdk" in 21.*) ;; *) echo "JAVA_HOME is JDK $jdk, need 21" >&2; exit 1 ;; esac
if [[ "${GITHUB_ACTIONS:-}" == true && "$jdk" != "$JDK_EXPECTED"* ]]; then
  echo "JDK $jdk on CI, expected $JDK_EXPECTED.x" >&2; exit 1
fi

# Maven
if [[ ! -x "$BENCH_TOOLS/apache-maven-$MAVEN_VERSION/bin/mvn" ]]; then
  tgz="$BENCH_TOOLS/dl/apache-maven-$MAVEN_VERSION-bin.tar.gz"
  fetch "https://archive.apache.org/dist/maven/maven-4/$MAVEN_VERSION/binaries/apache-maven-$MAVEN_VERSION-bin.tar.gz" "$tgz" 512 "$MAVEN_SHA512"
  tar -xzf "$tgz" -C "$BENCH_TOOLS"
fi

# hyperfine
if [[ ! -x "$BENCH_TOOLS/bin/hyperfine" ]] || ! "$BENCH_TOOLS/bin/hyperfine" --version | grep -qx "hyperfine $HYPERFINE_VERSION"; then
  name="hyperfine-v$HYPERFINE_VERSION-$HF_TARGET"
  tgz="$BENCH_TOOLS/dl/$name.tar.gz"
  fetch "https://github.com/sharkdp/hyperfine/releases/download/v$HYPERFINE_VERSION/$name.tar.gz" "$tgz" 256 "$HF_SHA256"
  tar -xzf "$tgz" -C "$BENCH_TOOLS/dl"
  cp "$BENCH_TOOLS/dl/$name/hyperfine" "$BENCH_TOOLS/bin/hyperfine"
fi

echo "JDK:       $jdk ($JAVA_HOME)"
echo "Maven:     $("$BENCH_TOOLS/apache-maven-$MAVEN_VERSION/bin/mvn" -v 2>/dev/null | head -1)"
echo "hyperfine: $("$BENCH_TOOLS/bin/hyperfine" --version)"
