#!/bin/sh
set -eu

ROOT=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
TOOLS="$ROOT/.tools"
SEMGREP_VENV="$TOOLS/semgrep-venv"
APPSHARK_RUNTIME="$TOOLS/appshark"
APPSHARK_COMMIT=60ab8911eabd6b93c0967dbcf634468d274402b0
APPSHARK_JAR_SHA256=fff9b821d27f8e8d16bd0fd0ce787872e101f2f155c69f17e457c579f0e81202
JAVA11_HOME=/opt/homebrew/opt/openjdk@11

mkdir -p "$TOOLS"

if [ ! -x "$SEMGREP_VENV/bin/semgrep" ]; then
  UV_BIN=${UV_BIN:-/Users/zcy/.local/bin/uv}
  "$UV_BIN" venv "$SEMGREP_VENV"
  "$UV_BIN" pip install --python "$SEMGREP_VENV/bin/python" semgrep==1.171.0
fi

runtime_jar="$APPSHARK_RUNTIME/build/libs/AppShark-0.1.2-all.jar"
if [ -f "$runtime_jar" ]; then
  actual=$(shasum -a 256 "$runtime_jar" | awk '{print $1}')
  if [ "$actual" = "$APPSHARK_JAR_SHA256" ] \
    && [ -f "$APPSHARK_RUNTIME/config/tools/platforms/android-14/android.jar" ] \
    && [ -f "$APPSHARK_RUNTIME/config/tools/platforms/android-33/android.jar" ]; then
    printf '%s\n' "Static M0 tools already ready: $TOOLS"
    exit 0
  fi
  if [ "$actual" != "$APPSHARK_JAR_SHA256" ]; then
    printf '%s\n' "Existing AppShark runtime hash does not match the lock" >&2
    exit 1
  fi
fi

if [ ! -x "$JAVA11_HOME/bin/java" ]; then
  printf '%s\n' "JDK 11 unavailable at $JAVA11_HOME" >&2
  exit 1
fi
build_dir=$(mktemp -d /tmp/ampkit-appshark-build.XXXXXX)
trap 'rm -rf "$build_dir"' EXIT INT TERM
git clone --filter=blob:none https://github.com/bytedance/appshark.git "$build_dir/source"
git -C "$build_dir/source" checkout --detach "$APPSHARK_COMMIT"
JAVA_HOME="$JAVA11_HOME" "$build_dir/source/gradlew" -p "$build_dir/source" build -x test

mkdir -p \
  "$APPSHARK_RUNTIME/build/libs" \
  "$APPSHARK_RUNTIME/config/tools"
cp "$build_dir/source/build/libs/AppShark-0.1.2-all.jar" "$runtime_jar"
cp "$build_dir/source/config/EngineConfig.json5" "$APPSHARK_RUNTIME/config/EngineConfig.json5"
cp "$build_dir/source/config/tools/ApkName.sh" "$APPSHARK_RUNTIME/config/tools/ApkName.sh"
rm -rf "$APPSHARK_RUNTIME/config/tools/platforms"
cp -R "$build_dir/source/config/tools/platforms" "$APPSHARK_RUNTIME/config/tools/platforms"
chmod +x "$APPSHARK_RUNTIME/config/tools/ApkName.sh"

actual=$(shasum -a 256 "$runtime_jar" | awk '{print $1}')
if [ "$actual" != "$APPSHARK_JAR_SHA256" ]; then
  printf '%s\n' "Built AppShark JAR hash does not match the lock: $actual" >&2
  exit 1
fi
printf '%s\n' "Static M0 tools ready: $TOOLS"
