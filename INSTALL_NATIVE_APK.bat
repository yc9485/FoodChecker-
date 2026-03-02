@echo off
echo ========================================
echo Installing Native Food Scanner APK
echo ========================================
echo.

echo Checking for connected devices...
adb devices

echo.
echo Installing APK...
adb install -r FoodScannerNative\app\build\outputs\apk\debug\app-debug.apk

echo.
echo ========================================
echo Installation Complete!
echo ========================================
pause
