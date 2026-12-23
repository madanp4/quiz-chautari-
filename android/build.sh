set -e
J=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf o assets;mkdir -p o/c assets/www;cp -r ../docs/index.html ../docs/data ../docs/img ../docs/icons ../docs/manifest.webmanifest assets/www/
mkdir -p o/gen;aapt package -f -m -J o/gen -M AndroidManifest.xml -S res -I $J
javac -nowarn --release 8 -cp $J -d o/c src/com/quizchautari/app/*.java o/gen/com/quizchautari/app/R.java 2>&1 | grep -v "^warning\|^[0-9] warning" || true
dalvik-exchange --dex --min-sdk-version=24 --output=o/classes.dex o/c
aapt package -f -M AndroidManifest.xml -S res -A assets -I $J -F o/a.apk
(cd o && aapt add a.apk classes.dex >/dev/null)
zipalign -f -p 4 o/a.apk o/b.apk
[ -f quiz.keystore ]||{ echo "Put your signing key at android/quiz.keystore first";exit 1; }
apksigner sign --ks quiz.keystore --ks-pass env:QUIZ_KEY_PASS --out "Quiz Chautari.apk" o/b.apk
apksigner verify --verbose "Quiz Chautari.apk" | head -5
aapt dump badging "Quiz Chautari.apk" | grep -E "^package|sdk|target|label=|launchable|icon-640|native"
