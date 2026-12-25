#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
tap "Midterm grade"
adb shell input text 70
tap "Final grade"
adb shell input text 85
adb shell input keyevent KEYCODE_BACK
sleep 2
tap "Calculate"
shot result "Average 79.00"

tap "Final grade"
adb shell input text 0
adb shell input keyevent KEYCODE_BACK
sleep 2
shot error "Enter a value between 0 and 100"
