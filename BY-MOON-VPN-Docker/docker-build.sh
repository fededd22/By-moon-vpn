#!/usr/bin/env bash
set -euo pipefail
echo "[BY MOON] Building debug APK..."
gradle --no-daemon --stacktrace assembleDebug
APK="app/build/outputs/apk/debug/app-debug.apk"
test -s "$APK"
echo
echo "Build successful: $APK"
