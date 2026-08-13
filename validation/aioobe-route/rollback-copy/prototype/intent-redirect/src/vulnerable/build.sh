#!/bin/bash
set -e
FIXTURE_DIR="$(cd "$(dirname "$0")" && pwd)"
SDK_ROOT="${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}"
BUILD_TOOLS="$SDK_ROOT/build-tools/34.0.0"
PLATFORM="$SDK_ROOT/platforms/android-34/android.jar"
PKG="dev.ampkit.fixture.vulnerable"

echo "Building vulnerable fixture APK..."
mkdir -p "$FIXTURE_DIR/build/gen"
mkdir -p "$FIXTURE_DIR/build/obj"

# Compile Java source
"$BUILD_TOOLS/aapt2" compile --dir "$FIXTURE_DIR" --output "$FIXTURE_DIR/build/gen/resources.zip"
"$BUILD_TOOLS/aapt2" link -o "$FIXTURE_DIR/build/manifest.apk \
    --manifest "$FIXTURE_DIR/AndroidManifest.xml" \
    -I "$PLATFORM" \
    --java "$FIXTURE_DIR/build/gen" \
    "$FIXTURE_DIR/build/gen/resources.zip"

# Compile Java with javac
javac -source 8 -target 8 -d "$FIXTURE_DIR/build/obj" \
    -classpath "$PLATFORM" \
    "$FIXTURE_DIR/JumpActivity.java" \
    "$FIXTURE_DIR/build/gen/$PKG/R.java"

# Convert to DEX
"$BUILD_TOOLS/d8" --output "$FIXTURE_DIR/build/dex" \
    "$FIXTURE_DIR/build/obj/dev/ampkit/fixture/vulnerable/*.class"

# Package APK
cp "$FIXTURE_DIR/build/manifest.apk" "$FIXTURE_DIR/build/base.apk"
cd "$FIXTURE_DIR/build"
mkdir -p dex
cp ../dex/classes.dex dex/classes.dex
"$BUILD_TOOLS/aapt2" add base.apk dex/classes.dex

# Align and sign
"$BUILD_TOOLS/zipalign" -f 4 base.apk aligned.apk
"$BUILD_TOOLS/apksigner" sign \
    --key "$FIXTURE_DIR/../signing/key.pk8" \
    --cert "$FIXTURE_DIR/../signing/cert.pem" \
    aligned.apk

cp aligned.apk "$FIXTURE_DIR/../apks/vulnerable.apk"
echo "Built: vulnerable.apk"
