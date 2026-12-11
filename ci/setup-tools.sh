#!/usr/bin/env bash
# Installs the pinned tools into $BENCH_TOOLS (default: work/tools) and checks the JDK.
#   JDK 21:            provided by actions/setup-java in the workflow (or JAVA_HOME locally); checked here.
#   Maven 4.0.0-rc-3:  from archive.apache.org, SHA-512 verified.
#   mvnd 2.0.0-rc-3:   from archive.apache.org (embeds Maven 4.0.0-rc-3), SHA-512 verified; warm S3-S7 cells only.
#   Maven 3.9.16:      from archive.apache.org, SHA-512 verified (MAVEN_LINE=3 jobs).
#   mvnd 1.0.6:        from archive.apache.org (embeds Maven 3.9), SHA-512 verified; warm cells of MAVEN_LINE=3 jobs.
#   hyperfine 2.0.0:   GitHub release binary, SHA-256 verified.
# Gradle comes from each project's wrapper; run-project.sh downloads the distribution before any timed build.
# Linux x86_64 on CI; macOS (arm64 or x86_64) works for local checks.
set -euo pipefail
REPO="$(cd "$(dirname "$0")/.." && pwd)"
BENCH_TOOLS="${BENCH_TOOLS:-$REPO/work/tools}"
mkdir -p "$BENCH_TOOLS/dl" "$BENCH_TOOLS/bin"

MAVEN_VERSION=4.0.0-rc-3
MAVEN_SHA512=cbc1cd352929685d72d8b64099e92591947ecb65dfcf79db50c6d2ccdbdfd410be257240028bbc7032481b2744465b691f46d596c3b7294f38b9744732aaea63
MVND_VERSION=2.0.0-rc-3
MAVEN3_VERSION=3.9.16
MAVEN3_SHA512=831a8591fe20c8243b1dbe7d71e3244f31d1665b0804b2e825e38cbbe5ce0cafb8338851f90780735568773e0a6cd07bbec107cda0b896b008b861075358b6f6
MVND1_VERSION=1.0.6
HYPERFINE_VERSION=2.0.0
JDK_EXPECTED=21.0.13   # Temurin 21.0.13.1+2 on CI (setup-java); the local runs used Homebrew OpenJDK 21.0.13.1

case "$(uname -s)-$(uname -m)" in
  Linux-x86_64)  HF_TARGET=x86_64-unknown-linux-gnu; HF_SHA256=ae2beda2ac99c098427e4f755244552daf20e514422889cca6d44421e2d93c87
                 MVND_TARGET=linux-amd64;    MVND_SHA512=0ce79f554c45c8a978b48dc11d0df781395448b57294fceda97cc74d376127c3a63a1c355e8c49f0979aa8304625240def526f865ca574cf58f5e5f1052f58ae
                 MVND1_SHA512=a758f66fff0d099f1e6b03d5d60cf133af26a2144f70b08ce1a1d816a667ae56eb4138bf10e1e78482f93db26519004bc7a7dfd9082cbf85d8089bf6fedda132 ;;
  Darwin-arm64)  HF_TARGET=aarch64-apple-darwin;     HF_SHA256=590b839cfea386b384ce0b42d16daf2910277cf30950656194bb3a5f20dea81e
                 MVND_TARGET=darwin-aarch64; MVND_SHA512=5ea53ceb2fa648249251b83b561994350a4811cbedc16fafdc52ac5e4417e140976932523ddf548d3c8065d60a5976882309bf517517957a4b460535ea0fde4e
                 MVND1_SHA512=23dba2b10b8d5344f69c5e7b5e17013ed875308d9fbab3f75b07b24f3ba1457125a6f8427aabdc153b717c43e78449402aee2c48fe5eae39131d2d81552c065a ;;
  Darwin-x86_64) HF_TARGET=x86_64-apple-darwin;      HF_SHA256=8afe204926afefa406ad320cef0672b739e5f676c623fbd6d43d779bacd684e3
                 MVND_TARGET=darwin-amd64;   MVND_SHA512=8d417e572c2caaae7cca2604dc17eaa6b6a6de8ee6b9cded288c11b0010348546995690c645e38020e79e0de64c8d579889e5c6c2a101ed254a1beaf3811cfc7
                 MVND1_SHA512=4c314afad5b0a7ddd5f25e33a2fe244fb3de33cea71b17a543c9ebd48faff0e6139c31712e728839e408561cb678c19bb16a1152b6e4033ae81a8d8ccae0d10b ;;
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

# mvnd, installed as $BENCH_TOOLS/mvnd
if [[ ! -x "$BENCH_TOOLS/mvnd/bin/mvnd" ]]; then
  name="maven-mvnd-$MVND_VERSION-$MVND_TARGET"
  tgz="$BENCH_TOOLS/dl/$name.tar.gz"
  fetch "https://archive.apache.org/dist/maven/mvnd/$MVND_VERSION/$name.tar.gz" "$tgz" 512 "$MVND_SHA512"
  tar -xzf "$tgz" -C "$BENCH_TOOLS"
  mv "$BENCH_TOOLS/$name" "$BENCH_TOOLS/mvnd"
fi

# Maven 3.9
if [[ ! -x "$BENCH_TOOLS/apache-maven-$MAVEN3_VERSION/bin/mvn" ]]; then
  tgz="$BENCH_TOOLS/dl/apache-maven-$MAVEN3_VERSION-bin.tar.gz"
  fetch "https://archive.apache.org/dist/maven/maven-3/$MAVEN3_VERSION/binaries/apache-maven-$MAVEN3_VERSION-bin.tar.gz" "$tgz" 512 "$MAVEN3_SHA512"
  tar -xzf "$tgz" -C "$BENCH_TOOLS"
fi

# mvnd 1.x, installed as $BENCH_TOOLS/mvnd1
if [[ ! -x "$BENCH_TOOLS/mvnd1/bin/mvnd" ]]; then
  name="maven-mvnd-$MVND1_VERSION-$MVND_TARGET"
  tgz="$BENCH_TOOLS/dl/$name.tar.gz"
  fetch "https://archive.apache.org/dist/maven/mvnd/$MVND1_VERSION/$name.tar.gz" "$tgz" 512 "$MVND1_SHA512"
  tar -xzf "$tgz" -C "$BENCH_TOOLS"
  mv "$BENCH_TOOLS/$name" "$BENCH_TOOLS/mvnd1"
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
echo "mvnd:      $("$BENCH_TOOLS/mvnd/bin/mvnd" --version 2>/dev/null | grep -m1 -i 'mvnd')"
"$BENCH_TOOLS/mvnd/bin/mvnd" --stop >/dev/null 2>&1 || true   # --version starts a daemon; no daemon before the builds
echo "Maven 3:   $("$BENCH_TOOLS/apache-maven-$MAVEN3_VERSION/bin/mvn" -v 2>/dev/null | head -1)"
echo "mvnd 1:    $("$BENCH_TOOLS/mvnd1/bin/mvnd" --version 2>/dev/null | grep -m1 -i 'mvnd')"
"$BENCH_TOOLS/mvnd1/bin/mvnd" --stop >/dev/null 2>&1 || true
echo "hyperfine: $("$BENCH_TOOLS/bin/hyperfine" --version)"
