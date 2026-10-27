#!/bin/sh
set -eu

# Build ground-truth Flutter MethodChannel fixture APKs.
#
# These are NOT full Flutter builds — they are the *structure* a Flutter AOT APK
# has (libapp.so + libflutter.so + flutter_assets + classes.dex), where:
#   - libapp.so carries the channel name "com.example/browser" as a string
#     (exactly as an un-obfuscated Flutter build would leak it), and
#   - classes.dex carries a real native MethodChannel handler, compiled via
#     d8 and round-tripped through JADX by the ground-truth test.
#
# This exercises the full native-plugin audit path (detect → surface → JADX →
# align → guard → six-gate) without a multi-minute Flutter/gradle build.

ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
SDK=/Users/zcy/Library/Android/sdk
BUILD_TOOLS="$SDK/build-tools/37.0.0"
ANDROID_JAR="$SDK/platforms/android-36.1/android.jar"
KEYSTORE="$ROOT/fixture-test.keystore"
KEY_ALIAS=ampkit-fixture
KEY_PASS=ampkit-test-only

if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -noprompt \
    -keystore "$KEYSTORE" -storepass "$KEY_PASS" -keypass "$KEY_PASS" \
    -alias "$KEY_ALIAS" -keyalg RSA -keysize 2048 -validity 3650 \
    -dname "CN=AMPKIT Local Fixture,OU=Prototype,O=AMPKIT,L=Local,ST=Local,C=CN"
fi

# Write the Flutter placeholder payloads (libapp.so / libflutter.so / snapshot).
write_flutter_payloads() {
  payload_dir=$1
  mkdir -p "$payload_dir/lib/arm64-v8a" "$payload_dir/assets/flutter_assets"
  # libapp.so: an ELF magic prefix + the channel name as a NUL-delimited string,
  # so surface_extract's printable-run scanner sees "com.example/browser".
  printf '\x7fELF\x00\x00\x00com.example/browser\x00' > "$payload_dir/lib/arm64-v8a/libapp.so"
  # libflutter.so: engine marker (detect_flutter only checks its presence).
  printf '\x7fELF' > "$payload_dir/lib/arm64-v8a/libflutter.so"
  # AOT snapshot flags (product + dedup_instructions => un-obfuscated AOT).
  printf 'product,dedup_instructions' > "$payload_dir/assets/flutter_assets/isolate_snapshot_data"
}

build_fixture() {
  fixture_name=$1
  package_path=$2
  src_dir="$ROOT/fixtures/$fixture_name"
  out_dir="$ROOT/build/$fixture_name"
  apk_dir="$ROOT/apks"

  mkdir -p "$out_dir/classes" "$out_dir/dex" "$out_dir/flutter" "$apk_dir"

  javac -source 8 -target 8 -encoding UTF-8 \
    -classpath "$ANDROID_JAR" \
    -d "$out_dir/classes" \
    "$src_dir/src/$package_path/MainActivity.java" \
    "$ROOT"/stubs/io/flutter/plugin/common/*.java

  jar cf "$out_dir/classes.jar" -C "$out_dir/classes" .
  "$BUILD_TOOLS/d8" --lib "$ANDROID_JAR" --min-api 23 --output "$out_dir/dex" "$out_dir/classes.jar"

  "$BUILD_TOOLS/aapt2" link \
    -I "$ANDROID_JAR" \
    --manifest "$src_dir/AndroidManifest.xml" \
    --min-sdk-version 23 \
    --target-sdk-version 28 \
    -o "$out_dir/unsigned.apk"

  cp "$out_dir/unsigned.apk" "$out_dir/with-dex.apk"
  (cd "$out_dir/dex" && zip -q "$out_dir/with-dex.apk" classes.dex)

  # Add Flutter placeholder payloads (libapp.so with channel name, etc.).
  write_flutter_payloads "$out_dir/flutter"
  (cd "$out_dir/flutter" && zip -qr "$out_dir/with-dex.apk" lib assets)

  "$BUILD_TOOLS/zipalign" -f 4 "$out_dir/with-dex.apk" "$out_dir/aligned.apk"
  "$BUILD_TOOLS/apksigner" sign \
    --ks "$KEYSTORE" --ks-pass "pass:$KEY_PASS" --key-pass "pass:$KEY_PASS" \
    --ks-key-alias "$KEY_ALIAS" \
    --out "$apk_dir/$fixture_name.apk" "$out_dir/aligned.apk"
  "$BUILD_TOOLS/apksigner" verify --verbose "$apk_dir/$fixture_name.apk"
}

build_fixture vulnerable dev/ampkit/fixture/fluttervuln
build_fixture safe dev/ampkit/fixture/fluttersafe

# Record hashes so ground-truth tests and future diffs are reproducible.
(
  cd "$ROOT/apks"
  shasum -a 256 vulnerable.apk safe.apk > sha256.txt
)
