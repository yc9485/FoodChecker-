@echo off
echo ========================================
echo Food Scanner App - Build Script
echo ========================================
echo.

echo Checking Node.js installation...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not installed!
    echo Please install Node.js from: https://nodejs.org/
    echo.
    pause
    exit /b 1
)

echo Node.js found!
echo.

echo Installing dependencies...
call npm install
if %errorlevel% neq 0 (
    echo ERROR: Failed to install dependencies
    pause
    exit /b 1
)

echo.
echo ========================================
echo Setup complete!
echo ========================================
echo.
echo Choose an option:
echo 1. Start development server (use with Expo Go app)
echo 2. Build APK (requires Expo account)
echo 3. Exit
echo.

set /p choice="Enter your choice (1-3): "

if "%choice%"=="1" (
    echo.
    echo Starting Expo development server...
    echo Install Expo Go on your phone and scan the QR code
    echo.
    call npm start
) else if "%choice%"=="2" (
    echo.
    echo Installing EAS CLI...
    call npm install -g eas-cli
    echo.
    echo Please login to your Expo account:
    call eas login
    echo.
    echo Configuring build...
    call eas build:configure
    echo.
    echo Building APK (this will take 10-20 minutes)...
    call eas build --platform android --profile preview
    echo.
    echo Build started! Check the URL provided above to download your APK
) else (
    echo Exiting...
    exit /b 0
)

pause
