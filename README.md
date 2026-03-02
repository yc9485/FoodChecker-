# Food Scanner App

A React Native mobile app that scans food packages and identifies allergens, additives, and dietary concerns based on user preferences.

## Features

- 📸 Camera integration to scan food packages
- 🥜 Allergen detection (peanuts, nuts, milk, eggs, fish, shellfish, soy, wheat, sesame)
- 🚫 Food additive identification (MSG, artificial colors, sulfites, etc.)
- 🌱 Dietary preference support (gluten-free, lactose-free, vegan)
- 💾 Persistent user preferences
- ⚠️ Real-time warnings for concerning ingredients

## Setup

1. Install dependencies:
```bash
npm install
```

2. Start the development server:
```bash
npm start
```

3. Run on your device:
- For Android: `npm run android`
- For iOS: `npm run ios`
- Or scan the QR code with Expo Go app

## AI Integration Options

The app currently uses mock data for demonstration. To enable real image analysis, you can integrate:

### Option 1: Google Cloud Vision API (Recommended)
- Free tier: 1,000 requests/month
- Excellent OCR accuracy
- Setup: https://cloud.google.com/vision/docs/ocr

### Option 2: Hugging Face Inference API
- Free tier available
- Models: BLIP, TrOCR for text extraction
- Setup: https://huggingface.co/inference-api

### Option 3: OpenRouter
- Access to multiple free AI models
- Good for text analysis
- Setup: https://openrouter.ai/

## Building APK

To build an Android APK:

```bash
# Install EAS CLI
npm install -g eas-cli

# Configure build
eas build:configure

# Build APK
eas build --platform android --profile preview
```

## Project Structure

```
├── App.js                      # Main app component
├── src/
│   ├── screens/
│   │   ├── PreferencesScreen.js   # User preferences setup
│   │   ├── ScannerScreen.js       # Camera/image picker
│   │   └── ResultsScreen.js       # Analysis results
│   └── services/
│       └── aiService.js           # AI/OCR integration
├── app.json                    # Expo configuration
└── package.json
```

## Customization

Edit `src/services/aiService.js` to integrate your preferred AI service for real image analysis.

## License

MIT
