#!/usr/bin/env bash
# Applies the built patches to the latest official APK and checks the resulting manifest and code.
set -euo pipefail
DESKTOP_VERSION=2.8.0
DESKTOP_SHA256=75553a93e8fe8e12032a0e0ce1129191a8acd6e8198362e43dc2611214e5ead0
out=build/verify; mkdir -p "$out"
./gradlew :patches:buildAndroid --no-daemon

gh release download -R XiaoYouChR/Ghost-Downloader-3 -p '*Android-arm64-v8a.apk' -O "$out/original.apk" --clobber
gh release download "v$DESKTOP_VERSION" -R MorpheApp/morphe-desktop -p "morphe-desktop-$DESKTOP_VERSION-all.jar" -O "$out/desktop.jar" --clobber
echo "$DESKTOP_SHA256  $out/desktop.jar" | sha256sum -c -

tools=$(ls -d "$ANDROID_HOME"/build-tools/* | sort -V | tail -1)
cert=$("$tools/apksigner" verify --print-certs "$out/original.apk" | sed -n 's/.*certificate SHA-256 digest: //p' | head -1)
grep -rq "$cert" patches/src/main/kotlin || { echo "Unexpected signing certificate: $cert"; exit 1; }

find . -name '*.mp[pe]' -not -path './node_modules/*' -exec ls -l {} +
mpp=$(find patches/build -name '*.mpp' -not -name '*sources*' -not -name '*javadoc*' | head -1)
[ -n "$mpp" ] || { echo "No patches file was built"; exit 1; }
java -jar "$out/desktop.jar" patch -p "$mpp" --exclusive -e "Start on boot" -e "Show in external downloader lists" \
  -o "$out/patched.apk" "$out/original.apk"

"$tools/aapt2" dump badging "$out/patched.apk" | head -1
"$tools/aapt2" dump xmltree --file AndroidManifest.xml "$out/patched.apk" > "$out/manifest.txt"
"$tools/aapt2" dump xmltree --file AndroidManifest.xml "$out/original.apk" > "$out/original.txt"
diff "$out/original.txt" "$out/manifest.txt" | grep '^[<>]' | sed 's/(line=[0-9]*)//' > "$out/changes.txt" || true
for s in RECEIVE_BOOT_COMPLETED io.github.poiuntwl.ghost.extension.BootReceiver intent.action.BOOT_COMPLETED MY_PACKAGE_REPLACED; do
  grep -q "$s" "$out/manifest.txt" || { echo "Missing in manifest: $s"; exit 1; }
done
filters() { grep -c 'E: intent-filter' "$1"; }
[ "$(filters "$out/manifest.txt")" -eq "$(( $(filters "$out/original.txt") + 2 ))" ] || { echo "Expected two new intent filters"; exit 1; }
unzip -p "$out/patched.apk" 'classes*.dex' | grep -ac 'Lio/github/poiuntwl/ghost/extension/BootReceiver;' >/dev/null || { echo "BootReceiver code is missing"; exit 1; }
echo "Verified."
