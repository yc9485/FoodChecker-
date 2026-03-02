# Setup and Installation Guide

## Prerequisites

### 1. Install Node.js
Download and install Node.js from: https://nodejs.org/
- Choose the LTS (Long Term Support) version
- This will also install npm (Node Package Manager)

### 2. Verify Installation
After installing Node.js, open a new terminal and run:
```bash
node --version
npm --version
```

## Quick Start Options

### Option A: Using Expo Go (Fastest - No Build Required)

1. Install Expo Go on your phone:
   - Android: https://play.google.com/store/apps/details?id=host.exp.exponent
   - iOS: https://apps.apple.com/app/expo-go/id982107779

2. In this project folder, run:
```bash
npm install
npm start
```

3. Scan the QR code with:
   - Android: Expo Go app
   - iOS: Camera app (opens in Expo Go)

### Option B: Build APK for Android (Permanent Installation)

1. Install dependencies:
```bash
npm install
```

2. Install EAS CLI globally:
```bash
npm install -g eas-cli
```

3. Create Expo account (free):
   - Go to https://expo.dev/signup
   - Or run `eas login` and follow prompts

4. Configure the build:
```bash
eas build:configure
```

5. Build APK:
```bash
eas build --platform android --profile preview
```

6. Wait for build to complete (10-20 minutes)
7. Download APK from the link provided
8. Transfer to your phone and install

### Option C: Local Build (Advanced)

For local Android builds without EAS:

1. Install Android Studio
2. Set up Android SDK
3. Run:
```bash
npm install
npx expo prebuild
npx expo run:android
```

## Troubleshooting

### "npm is not recognized"
- Restart your terminal after installing Node.js
- Make sure Node.js installation completed successfully
- Check if Node.js is in your PATH environment variable

### Camera not working in Expo Go
- Grant camera permissions when prompted
- Some features may require a standalone build

### Build fails
- Make sure you're logged into Expo: `eas login`
- Check your internet connection
- Try: `npm install` again

## Next Steps After Installation

1. Open the app
2. Set your dietary preferences (allergens, gluten-free, vegan, etc.)
3. Tap "Take Photo" to scan a food package
4. View the analysis results

## Need Help?

- Expo Documentation: https://docs.expo.dev/
- EAS Build Guide: https://docs.expo.dev/build/setup/
