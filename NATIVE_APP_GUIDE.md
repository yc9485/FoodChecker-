# Food Scanner Native Android App

## Overview
This is a native Android app built with Kotlin and Jetpack Compose that uses Google ML Kit for real OCR (Optical Character Recognition) to scan food packages and detect allergens, additives, and dietary restrictions.

## Features
- ✅ Real OCR using Google ML Kit (works offline, no API key needed)
- ✅ Multilingual support (English, French, German, Spanish, Swedish, Arabic, Chinese)
- ✅ Camera and gallery image selection
- ✅ Allergen detection (peanuts, milk, eggs, wheat, soy, tree nuts, fish, shellfish, sesame)
- ✅ Additive detection (E621/MSG, E102/Tartrazine, E211/Sodium Benzoate, E110, E951/Aspartame)
- ✅ Dietary preferences (gluten-free, lactose-free, vegan)
- ✅ Standalone APK (no development server needed)

## Technology Stack
- Kotlin
- Jetpack Compose (modern UI)
- Google ML Kit Text Recognition
- CameraX for camera functionality
- DataStore for preferences storage
- Material 3 design

## Project Structure
```
FoodScannerNative/
├── app/
│   ├── src/main/
│   │   ├── java/com/foodscanner/app/
│   │   │   ├── MainActivity.kt - Main entry point
│   │   │   ├── analyzer/
│   │   │   │   ├── IngredientAnalyzer.kt - Analyzes detected text
│   │   │   │   └── IngredientDatabase.kt - Multilingual ingredient database
│   │   │   ├── data/
│   │   │   │   ├── PreferencesManager.kt - User preferences storage
│   │   │   │   ├── ScanResult.kt - Scan result data model
│   │   │   │   └── UserPreferences.kt - User preferences data model
│   │   │   ├── ocr/
│   │   │   │   └── TextRecognizer.kt - ML Kit OCR wrapper
│   │   │   └── ui/
│   │   │       ├── screens/
│   │   │       │   ├── PreferencesScreen.kt - User preferences UI
│   │   │       │   ├── ScannerScreen.kt - Camera/gallery scanner UI
│   │   │       │   └── ResultsScreen.kt - Scan results display
│   │   │       └── theme/
│   │   │           └── Theme.kt - App theme
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Building the App

### Option 1: Using Batch File
```batch
BUILD_NATIVE_APK.bat
```

### Option 2: Manual Build
```batch
cd FoodScannerNative
gradlew.bat clean assembleDebug
```

The APK will be located at:
```
FoodScannerNative/app/build/outputs/apk/debug/app-debug.apk
```

## Installing on Phone

### Option 1: Using Batch File
```batch
INSTALL_NATIVE_APK.bat
```

### Option 2: Manual Install
```batch
adb install -r FoodScannerNative/app/build/outputs/apk/debug/app-debug.apk
```

## How It Works

1. **Preferences Screen**: User selects allergens, additives to avoid, and dietary preferences
2. **Scanner Screen**: User takes a photo or selects from gallery
3. **OCR Processing**: ML Kit recognizes text from the image (offline)
4. **Analysis**: Text is analyzed against the multilingual ingredient database
5. **Results Screen**: Displays warnings, detected ingredients, and recognized text

## Multilingual Support

The app detects ingredients in multiple languages using **dual OCR engines**:

### Latin Script OCR (ML Kit Latin Recognizer)
- English: milk, eggs, wheat, etc.
- French: lait, œuf, blé, etc.
- German: milch, ei, weizen, etc.
- Spanish: leche, huevo, trigo, etc.
- Swedish: mjölk, ägg, vete, etc. (ä, ö, å fully supported)
- And other Latin-based languages

### Chinese Script OCR (ML Kit Chinese Recognizer)
- Simplified Chinese: 牛奶, 鸡蛋, 小麦, etc.
- Traditional Chinese: 牛奶, 雞蛋, 小麥, etc.

### Keyword Matching (Limited OCR)
- Arabic: حليب, بيض, قمح, etc. (keywords in database, OCR may struggle)

Both recognizers run in parallel for better multilingual detection.

## Advantages Over React Native Version

1. **Real OCR**: Uses Google ML Kit instead of mock data
2. **Offline**: Works completely offline, no internet required
3. **No Development Server**: Standalone APK, no Metro bundler needed
4. **Better Performance**: Native code runs faster
5. **Easier Maintenance**: No React Native compatibility issues

## Requirements

- Android SDK 24+ (Android 7.0+)
- Camera permission
- ~50MB storage for ML Kit models (downloaded automatically on first use)

## Notes

- ML Kit models are downloaded automatically on first use
- OCR works best with clear, well-lit images
- The app stores user preferences locally using DataStore
- No internet connection or API keys required
