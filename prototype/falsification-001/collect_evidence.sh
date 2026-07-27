#!/bin/sh
set -eu

ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
SDK=/Users/zcy/Library/Android/sdk
ADB="$SDK/platform-tools/adb"
AAPT2="$SDK/build-tools/37.0.0/aapt2"
APKSIGNER="$SDK/build-tools/37.0.0/apksigner"
DEVICE=${1:-492b05e2}
RUN_ID=$(date '+%Y%m%dT%H%M%S%z')
EVIDENCE="$ROOT/evidence/$RUN_ID"
MARKER="AMPKIT_$(date '+%Y%m%dT%H%M%S')"

mkdir -p "$EVIDENCE/environment" "$EVIDENCE/static" "$EVIDENCE/runtime"

date -Iseconds > "$EVIDENCE/environment/collected_at.txt"
uname -a > "$EVIDENCE/environment/host.txt"
java -version > "$EVIDENCE/environment/java_version.txt" 2>&1
jadx --version > "$EVIDENCE/environment/jadx_version.txt" 2>&1
"$ADB" version > "$EVIDENCE/environment/adb_version.txt" 2>&1
"$AAPT2" version > "$EVIDENCE/environment/aapt2_version.txt" 2>&1
"$ADB" devices -l > "$EVIDENCE/environment/adb_devices.txt" 2>&1
"$ADB" -s "$DEVICE" shell getprop > "$EVIDENCE/environment/device_getprop.txt" 2>&1
"$ADB" -s "$DEVICE" shell pm list packages > "$EVIDENCE/environment/device_packages.txt" 2>&1

for fixture in vulnerable safe; do
  apk="$ROOT/apks/$fixture.apk"
  shasum -a 256 "$apk" > "$EVIDENCE/static/$fixture.apk.sha256"
  "$APKSIGNER" verify --verbose --print-certs "$apk" > "$EVIDENCE/static/$fixture.signing.txt" 2>&1
  "$AAPT2" dump badging "$apk" > "$EVIDENCE/static/$fixture.badging.txt" 2>&1
  jadx -d "$EVIDENCE/static/$fixture-jadx" "$apk" > "$EVIDENCE/static/$fixture.jadx.txt" 2>&1
done

run_fixture() {
  fixture=$1
  package_name=$2
  scheme=$3
  apk="$ROOT/apks/$fixture.apk"
  start_log="$EVIDENCE/runtime/$fixture.am_start.txt"
  logcat_file="$EVIDENCE/runtime/$fixture.logcat.txt"
  poc_file="$EVIDENCE/runtime/$fixture.poc.txt"
  encoded_url="about%3Ablank%23$MARKER"
  deep_link="$scheme://probe?url=$encoded_url&marker=$MARKER"

  if ! "$ADB" -s "$DEVICE" install -r "$apk" > "$EVIDENCE/runtime/$fixture.install.txt" 2>&1; then
    printf '%s\n' "runtime not executed: APK installation failed; see $fixture.install.txt" \
      > "$EVIDENCE/runtime/$fixture.runtime_skipped.txt"
    return 0
  fi
  "$ADB" -s "$DEVICE" shell am force-stop "$package_name"
  "$ADB" -s "$DEVICE" logcat -c
  printf '%s\n' "$ADB -s $DEVICE shell am start -W -a android.intent.action.VIEW -d '$deep_link'" > "$poc_file"
  "$ADB" -s "$DEVICE" shell \
    "am start -W -a android.intent.action.VIEW -d '$deep_link'" > "$start_log" 2>&1
  sleep 2
  "$ADB" -s "$DEVICE" logcat -d -v threadtime -s AMPKIT_EVIDENCE:I '*:S' > "$logcat_file" 2>&1
}

run_fixture vulnerable dev.ampkit.fixture.vulnerable ampkit-vuln
run_fixture safe dev.ampkit.fixture.safe ampkit-safe

cp "$ROOT/judge_rule_v1.json" "$EVIDENCE/judge_rule_v1.json"
printf '%s\n' "$RUN_ID" > "$EVIDENCE/run_id.txt"
printf '%s\n' "$MARKER" > "$EVIDENCE/marker.txt"
find "$EVIDENCE" -type f ! -name artifact_sha256.txt -exec shasum -a 256 {} \; \
  | sort > "$EVIDENCE/artifact_sha256.txt"
printf '%s\n' "$EVIDENCE"
