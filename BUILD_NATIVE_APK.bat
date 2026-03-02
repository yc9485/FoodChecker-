@echo off
echo ========================================
echo Building Native Food Scanner APK
echo ========================================
echo.

cd FoodScannerNative

echo Cleaning previous build...
call gradlew.bat clean

echo.
echo Building debug APK...
call gradlew.bat assembleDebug

echo.
echo ========================================
echo Build Complete!
echo ========================================
echo.
echo APK Location: FoodScannerNative\app\build\outputs\apk\debug\app-debug.apk
echo.
echo To install on your phone, run:
echo adb install -r FoodScannerNative\app\build\outputs\apk\debug\app-debug.apk
echo.
pause
