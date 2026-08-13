#!/bin/sh
set -eu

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

build_fixture() {
  fixture_name=$1
  package_path=$2
  src_dir="$ROOT/fixtures/$fixture_name"
  out_dir="$ROOT/build/$fixture_name"
  apk_dir="$ROOT/apks"

  mkdir -p "$out_dir/classes" "$out_dir/dex" "$apk_dir"
  javac -source 8 -target 8 -encoding UTF-8 \
    -classpath "$ANDROID_JAR" \
    -d "$out_dir/classes" \
    "$src_dir/src/$package_path/MainActivity.java"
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
  "$BUILD_TOOLS/zipalign" -f 4 "$out_dir/with-dex.apk" "$out_dir/aligned.apk"
  "$BUILD_TOOLS/apksigner" sign \
    --ks "$KEYSTORE" --ks-pass "pass:$KEY_PASS" --key-pass "pass:$KEY_PASS" \
    --ks-key-alias "$KEY_ALIAS" \
    --out "$apk_dir/$fixture_name.apk" "$out_dir/aligned.apk"
  "$BUILD_TOOLS/apksigner" verify --verbose "$apk_dir/$fixture_name.apk"
}

build_fixture vulnerable dev/ampkit/fixture/vulnerable
build_fixture safe dev/ampkit/fixture/safe
build_fixture guard-ignored dev/ampkit/fixture/guardignored
build_fixture guard-wrong-branch dev/ampkit/fixture/guardwrongbranch
