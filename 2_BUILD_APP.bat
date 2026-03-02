@echo off
echo ========================================
echo Step 2: Building Food Scanner App
echo ========================================
echo.

echo Checking if Node.js is installed...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Node.js is not installed yet!
    echo Please run: 1_INSTALL_NODEJS.bat first
    echo.
    pause
    exit /b 1
)

echo Node.js is installed!
node --version
npm --version
echo.

echo Installing app dependencies (this may take a few minutes)...
call npm install
if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to install dependencies
    echo Please check your internet connection and try again
    pause
    exit /b 1
)

echo.
echo ========================================
echo Installation Complete!
echo ========================================
echo.
echo Now choose how you want to test the app:
echo.
echo OPTION A - QUICK TEST (Recommended):
echo   1. Install "Expo Go" app on your phone from Play Store
echo   2. Run: 3_START_APP.bat
echo   3. Scan QR code with Expo Go app
echo.
echo OPTION B - BUILD APK (Permanent):
echo   1. Create account at: https://expo.dev/signup
echo   2. Run: 4_BUILD_APK.bat
echo   3. Wait 10-20 minutes for build
echo   4. Download and install APK on phone
echo.
pause
