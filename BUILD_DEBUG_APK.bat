@echo off
echo ========================================
echo Building Debug APK
echo ========================================
echo.

set NODE_PATH=C:\Program Files\nodejs
set PATH=%NODE_PATH%;%PATH%

echo Step 1: Generating native Android project...
call "%NODE_PATH%\npx.cmd" expo prebuild --platform android --clean
if %errorlevel% neq 0 (
    echo ERROR: Failed to generate Android project
    pause
    exit /b 1
)

echo.
echo Step 2: Building debug APK...
echo This will take 5-10 minutes...
echo.

cd android
call gradlew.bat assembleDebug
if %errorlevel% neq 0 (
    echo ERROR: Build failed
    cd ..
    pause
    exit /b 1
)
cd ..

echo.
echo ========================================
echo Build Complete!
echo ========================================
echo.
echo APK Location:
echo android\app\build\outputs\apk\debug\app-debug.apk
echo.
echo To install on your phone:
echo 1. Connect phone via USB
echo 2. Enable USB debugging on phone
echo 3. Run: INSTALL_APK.bat
echo.
pause
