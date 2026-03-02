@echo off
echo ========================================
echo Food Scanner - Complete Installation
echo ========================================
echo.

echo Checking Node.js installation...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo.
    echo Node.js is not detected in this terminal session.
    echo This is normal after a fresh install.
    echo.
    echo Please CLOSE this window and double-click this file again.
    echo (Node.js needs a fresh terminal to work)
    echo.
    pause
    exit /b 1
)

echo Node.js detected!
node --version
npm --version
echo.

echo Installing app dependencies...
echo This will take 3-5 minutes. Please wait...
echo.
call npm install
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Installation failed
    echo Please check your internet connection and try again
    pause
    exit /b 1
)

echo.
echo ========================================
echo Installation Complete!
echo ========================================
echo.
echo Choose how to test the app:
echo.
echo 1 = Quick Test (with Expo Go app - RECOMMENDED)
echo 2 = Build APK (permanent installation)
echo 3 = Exit
echo.
set /p choice="Enter your choice (1-3): "

if "%choice%"=="1" (
    echo.
    echo ========================================
    echo Quick Test Mode
    echo ========================================
    echo.
    echo BEFORE CONTINUING:
    echo 1. Install "Expo Go" app on your phone
    echo    - Android: Google Play Store
    echo    - iPhone: App Store
    echo.
    echo 2. Make sure your phone and computer are on the same WiFi
    echo.
    pause
    echo.
    echo Starting development server...
    echo A QR code will appear - scan it with Expo Go app
    echo.
    call npm start
) else if "%choice%"=="2" (
    echo.
    echo ========================================
    echo Building APK
    echo ========================================
    echo.
    echo This requires an Expo account (free)
    echo Create one at: https://expo.dev/signup
    echo.
    pause
    echo.
    echo Installing build tools...
    call npm install -g eas-cli
    echo.
    echo Please login to Expo:
    call eas login
    echo.
    echo Configuring build...
    call eas build:configure
    echo.
    echo Starting build (10-20 minutes)...
    call eas build --platform android --profile preview
    echo.
    echo Build complete! Download APK from the URL above.
) else (
    echo Exiting...
    exit /b 0
)

pause
