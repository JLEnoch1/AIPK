#!/bin/bash
# Build all five intent-redirect fixture APKs.
# Requires: ANDROID_SDK_ROOT, JDK 8+ with javac, d8 (Android build tools)
set -e

PROTOTYPE_DIR="$(cd "$(dirname "$0")" && pwd)"
SDK_ROOT="${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}"
BUILD_TOOLS_DIR="$SDK_ROOT/build-tools"
# Find latest build-tools version
BUILD_TOOLS_VERSION=$(ls "$BUILD_TOOLS_DIR" | sort -V | tail -1)
BUILD_TOOLS="$BUILD_TOOLS_DIR/$BUILD_TOOLS_VERSION"
# Find latest platform version
PLATFORM_VERSION=$(ls "$SDK_ROOT/platforms/" | sort -V | tail -1)
PLATFORM="$SDK_ROOT/platforms/$PLATFORM_VERSION/android.jar"

# Generate signing key if not present
if [ ! -f "$PROTOTYPE_DIR/src/signing/key.pk8" ]; then
    echo "Generating debug signing key..."
    openssl genrsa -out "$PROTOTYPE_DIR/src/signing/key.pem" 2048
    openssl pkcs8 -topk8 -inform PEM -outform DER -in "$PROTOTYPE_DIR/src/signing/key.pem" -out "$PROTOTYPE_DIR/src/signing/key.pk8" -nocrypt
    openssl req -new -x509 -key "$PROTOTYPE_DIR/src/signing/key.pem" -out "$PROTOTYPE_DIR/src/signing/cert.pem" -days 10000 -subj "/CN=AMPKIT Fixture Debug"
fi

APKS_DIR="$PROTOTYPE_DIR/apks"
mkdir -p "$APKS_DIR"

FIXTURES=("vulnerable" "safe" "guard-ignored" "attacker-allowlist" "wrong-branch")

for FIXTURE in "${FIXTURES[@]}"; do
    echo "=== Building $FIXTURE ==="
    SRC_DIR="$PROTOTYPE_DIR/src/$FIXTURE"
    BUILD_DIR="$PROTOTYPE_DIR/build/$FIXTURE"

    # Clean build dir
    rm -rf "$BUILD_DIR"
    mkdir -p "$BUILD_DIR/gen" "$BUILD_DIR/obj" "$BUILD_DIR/dex"

    # Find the Java source file
    JAVA_FILE=$(find "$SRC_DIR" -name "*.java" | head -1)
    MANIFEST_FILE="$SRC_DIR/AndroidManifest.xml"

    # Extract package name from manifest
    PKG=$(grep 'package=' "$MANIFEST_FILE" | sed 's/.*package="\([^"]*\)".*/\1/')

    # Compile resources
    "$BUILD_TOOLS/aapt2" compile --dir "$SRC_DIR" --output "$BUILD_DIR/gen/resources.zip" 2>/dev/null || true

    # Link manifest
    "$BUILD_TOOLS/aapt2" link -o "$BUILD_DIR/base.apk" \
        --manifest "$MANIFEST_FILE" \
        -I "$PLATFORM" \
        --java "$BUILD_DIR/gen" \
        "$BUILD_DIR/gen/resources.zip" 2>/dev/null || {
        # Fallback: link without resources
        "$BUILD_TOOLS/aapt2" link -o "$BUILD_DIR/base.apk" \
            --manifest "$MANIFEST_FILE" \
            -I "$PLATFORM"
    }

    # Compile Java source
    R_FILE=$(find "$BUILD_DIR/gen" -name "R.java" 2>/dev/null | head -1)
    javac -source 8 -target 8 -d "$BUILD_DIR/obj" \
        -classpath "$PLATFORM" \
        ${R_FILE:-""} \
        "$JAVA_FILE" 2>/dev/null || {
        # Fallback: compile without R.java
        javac -source 8 -target 8 -d "$BUILD_DIR/obj" \
            -classpath "$PLATFORM" \
            "$JAVA_FILE"
    }

    # Convert to DEX
    "$BUILD_TOOLS/d8" --output "$BUILD_DIR/dex" \
        $(find "$BUILD_DIR/obj" -name "*.class")

    # Package APK: add classes.dex to base.apk at root level
    cd "$BUILD_DIR"
    cp "$BUILD_DIR/dex/classes.dex" classes.dex
    "$BUILD_TOOLS/aapt2" add base.apk classes.dex 2>/dev/null || {
        # Fallback: use zip to add at root
        zip -j base.apk classes.dex
    }

    # Align
    "$BUILD_TOOLS/zipalign" -f 4 "$BUILD_DIR/base.apk" "$BUILD_DIR/aligned.apk"

    # Sign with apksigner
    "$BUILD_TOOLS/apksigner" sign \
        --key "$PROTOTYPE_DIR/src/signing/key.pk8" \
        --cert "$PROTOTYPE_DIR/src/signing/cert.pem" \
        "$BUILD_DIR/aligned.apk"

    # Copy to apks directory
    cp "$BUILD_DIR/aligned.apk" "$APKS_DIR/$FIXTURE.apk"

    # Compute SHA-256
    SHA=$(shasum -a 256 "$APKS_DIR/$FIXTURE.apk" | cut -d' ' -f1)
    echo "  SHA-256: $SHA"
    echo "  Built: $APKS_DIR/$FIXTURE.apk"
done

# Write SHA-256 hashes
echo "=== Writing SHA-256 hashes ==="
cd "$APKS_DIR"
rm -f sha256.txt
for FIXTURE in "${FIXTURES[@]}"; do
    SHA=$(shasum -a 256 "$FIXTURE.apk" | cut -d' ' -f1)
    echo "$SHA  $FIXTURE.apk" >> sha256.txt
done
cat sha256.txt

# Cleanup build directories
rm -rf "$PROTOTYPE_DIR/build"

echo "=== All fixtures built successfully ==="
