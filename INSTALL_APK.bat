@echo off
echo ========================================
echo Installing APK on Phone
echo ========================================
echo.

set NODE_PATH=C:\Program Files\nodejs
set PATH=%NODE_PATH%;%PATH%

if not exist "android\app\build\outputs\apk\debug\app-debug.apk" (
    echo ERROR: APK not found!
    echo Please run BUILD_DEBUG_APK.bat first
    pause
    exit /b 1
)

echo Make sure:
echo 1. Phone is connected via USB
echo 2. USB debugging is enabled
echo 3. You've authorized this computer on your phone
echo.
pause

echo Installing APK...
call "%NODE_PATH%\npx.cmd" react-native run-android --variant=debug --no-packager
if %errorlevel% neq 0 (
    echo.
    echo Installation failed. Trying alternative method...
    echo.
    
    REM Try with adb directly
    if exist "%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" (
        "%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe" install -r "android\app\build\outputs\apk\debug\app-debug.apk"
    ) else (
        echo ERROR: ADB not found
        echo Please install Android SDK or use Expo Go method instead
    )
)

echo.
echo Installation complete!
echo Check your phone for the Food Scanner app
pause
