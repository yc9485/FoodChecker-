@echo off
echo ========================================
echo Step 1: Installing Node.js
echo ========================================
echo.
echo Opening Node.js download page...
echo.
echo INSTRUCTIONS:
echo 1. Click the GREEN button that says "LTS" (Recommended)
echo 2. Run the downloaded installer
echo 3. Click Next/Install (keep all defaults)
echo 4. Wait for installation to complete
echo 5. Come back and run: 2_BUILD_APP.bat
echo.
echo Opening browser now...
timeout /t 3
start https://nodejs.org/
echo.
echo After installing Node.js, close this window and run: 2_BUILD_APP.bat
pause
