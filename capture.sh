#!/usr/bin/env bash
set -euo pipefail
mkdir -p results
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r -t app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell settings put system accelerometer_rotation 0
adb shell settings put system user_rotation 0
adb shell wm size 1080x2160
adb shell wm density 440
sleep 2
adb logcat -c
run_tests() {
  adb shell am instrument -w "$@" ru.fittrack.test/androidx.test.runner.AndroidJUnitRunner
}
run_tests | tee results/tests.txt
adb pull /sdcard/Android/data/ru.fittrack/files/. results/
adb shell am start -n ru.fittrack/.MainActivity
sleep 2
adb shell settings put system user_rotation 1
sleep 3
adb exec-out screencap -p > results/landscape.png
adb shell wm density 240
sleep 3
run_tests -e wide true -e class 'ru.fittrack.WorkoutUiTest#roundTrip' | tee results/wide.txt
adb pull /sdcard/Android/data/ru.fittrack/files/detail.png results/wide.png
adb logcat -d -s FitLifecycle:D > results/lifecycle.txt
grep -F 'OK (5 tests)' results/tests.txt
grep -F 'OK (1 test)' results/wide.txt
