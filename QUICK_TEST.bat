@echo off
echo ========================================
echo Food Scanner - Quick Test
echo ========================================
echo.

set NODE_PATH=C:\Program Files\nodejs
set PATH=%NODE_PATH%;%PATH%

echo This method requires:
echo 1. "Expo Go" app installed on your phone (free from Play Store)
echo 2. Phone and computer on same WiFi network
echo.
echo NO ACCOUNT NEEDED!
echo.
pause

echo Starting development server...
echo.
echo A QR code will appear below.
echo Open Expo Go app on your phone and scan it.
echo.
call "%NODE_PATH%\npm.cmd" start

pause
