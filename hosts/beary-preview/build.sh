#!/bin/bash
set -eu
cd "$(dirname "$0")"
root=$(cd ../.. && pwd)
sdk=${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}
tools="$sdk/build-tools/35.0.1"
jar="$sdk/platforms/android-34/android.jar"
refs="$root/icm-workspace/references"
key="$root/.beary-preview.keystore"
mkdir -p "$root/build"
out=$(mktemp -d "$root/build/beary.XXXXXX")
mkdir -p "$out"/{classes,assets/{launcher,beary-gal}}
cp "$refs"/launcher/{Gaegu,Lora}-{Regular.ttf,Bold.ttf,OFL.txt} preview.js "$out/assets/launcher/"
cp "$refs"/beary-gal/{window-v2,night-v4}.png "$out/assets/beary-gal/"
sed 's|</html>|<script src="preview.js"></script></html>|' "$refs/launcher/index.html" > "$out/assets/launcher/index.html"
grep -q preview.js "$out/assets/launcher/index.html"
"$tools/aapt2" compile --dir res -o "$out/res.zip"
"$tools/aapt2" link -I "$jar" --manifest AndroidManifest.xml -A "$out/assets" -o "$out/base.apk" "$out/res.zip"
javac --release 8 -cp "$jar" -d "$out/classes" MainActivity.java
cd "$out"
"$tools/d8" --min-api 27 --lib "$jar" classes/com/beary/os/*.class
zip -q base.apk classes.dex
"$tools/zipalign" 4 base.apk aligned.apk
if [[ ! -f "$key" ]]; then
    (umask 077
     keytool -genkeypair -keystore "$key" -alias androiddebugkey -storepass android -keypass android \
        -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=BearyOS Local Preview")
fi
"$tools/apksigner" sign --ks "$key" --ks-pass pass:android --out BearyOS.apk aligned.apk
"$tools/apksigner" verify BearyOS.apk
"$tools/aapt" dump permissions BearyOS.apk
cp BearyOS.apk ../BearyOS.apk
echo "$root/build/BearyOS.apk"
