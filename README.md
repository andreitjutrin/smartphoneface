# Smartphone Face

Wear OS watch face for the Galaxy Watch 8 Classic, built in **Watch Face Format v2** (XML only, no code).
Design and spec: [DESIGN.md](DESIGN.md), `design/face.svg`.

- Battery arc + %, date, 12-hour time with AM/PM, steps, temperature and weather icon.
- Arc colour: amber > 30%, deep orange 11-30%, red <= 10%.
- Weather comes from the system weather data (no polling). If it is unavailable, temperature and icon hide and steps centre.
  WINDY uses the cloudy icon; an unknown condition shows temperature only. Temperature follows the watch's unit setting.
- Always-on: time, AM/PM and date only, dimmed.
- Nothing below y = 385 (of 480), so the Now Bar never covers the steps row.
- Fonts: Roboto Medium / Regular (Apache 2.0, see `FONT-LICENSE-Roboto.txt`).

## Files
- `app/src/main/res/raw/watchface.xml`: the watch face.
- `app/src/main/res/drawable-nodpi/icon_*.png`: weather icons rendered from `design/icon-*.svg`.

## Build, validate, install
```sh
./gradlew assembleDebug
java -jar wff-validator.jar 2 app/src/main/res/raw/watchface.xml   # from github.com/google/watchface
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am broadcast -a com.google.android.wearable.app.DEBUG_SURFACE \
  --es operation set-watchface --es watchFaceId com.andreitjutrin.smartphoneface
```
Or long-press the current face on the watch and pick **Smartphone Face**.
