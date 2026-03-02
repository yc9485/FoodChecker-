@echo off
echo ========================================
echo Building APK for Android
echo ========================================
echo.

echo Step 1: Installing EAS CLI...
call npm install -g eas-cli
echo.

echo Step 2: Login to Expo
echo (Create free account at https://expo.dev/signup if you don't have one)
echo.
call eas login
if %errorlevel% neq 0 (
    echo.
    echo Login failed. Please create an account at: https://expo.dev/signup
    pause
    exit /b 1
)
echo.

echo Step 3: Configuring build...
call eas build:configure
echo.

echo Step 4: Starting build (this takes 10-20 minutes)...
echo You can close this window and check build status at: https://expo.dev/accounts/[your-account]/projects/food-scanner/builds
echo.
call eas build --platform android --profile preview
echo.
echo ========================================
echo Build Complete!
echo ========================================
echo.
echo Download your APK from the URL shown above
echo Transfer it to your phone and install it
echo.
pause
