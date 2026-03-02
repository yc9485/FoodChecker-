# AI & Multilingual Setup Guide

## Current Status

The app is now set up with:
- ✅ Multilingual ingredient database (English, French, Spanish, German, Arabic, Chinese)
- ✅ Pattern matching for allergens and additives in multiple languages
- ⚠️ Mock OCR (needs real API integration)

## How to Enable Real AI/OCR

### Option 1: Google Cloud Vision API (Recommended)

**Best for**: Accurate text extraction, automatic language detection

**Setup Steps**:

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing one
3. Enable "Cloud Vision API"
4. Create API credentials (API Key)
5. Copy your API key
6. In `src/services/aiService.js`, replace:
   ```javascript
   const GOOGLE_VISION_API_KEY = 'YOUR_API_KEY_HERE';
   ```
7. Uncomment the Google Vision code in `extractTextFromImage()`

**Pricing**: 
- Free: 1,000 requests/month
- After: $1.50 per 1,000 requests

**Languages**: Automatically detects 50+ languages

---

### Option 2: Tesseract.js (Free, Offline)

**Best for**: Privacy, offline use, no API costs

**Setup Steps**:

1. Install Tesseract:
   ```bash
   npm install tesseract.js
   ```

2. In `src/services/aiService.js`, uncomment the Tesseract code

3. Download language packs you need:
   - `eng` - English
   - `fra` - French
   - `spa` - Spanish
   - `deu` - German
   - `ara` - Arabic
   - `chi_sim` - Chinese Simplified

**Pricing**: Completely free

**Languages**: 100+ languages (need to specify which ones)

**Note**: Slower than cloud APIs, runs on device

---

### Option 3: Azure Computer Vision

**Best for**: Enterprise features, high accuracy

**Setup Steps**:

1. Create Azure account
2. Create Computer Vision resource
3. Get API key and endpoint
4. Add to your code:

```javascript
async function extractTextFromImage(imageData) {
  const response = await fetch(
    `YOUR_ENDPOINT/vision/v3.2/read/analyze`,
    {
      method: 'POST',
      headers: {
        'Content-Type': 'application/octet-stream',
        'Ocp-Apim-Subscription-Key': 'YOUR_API_KEY'
      },
      body: imageData.base64
    }
  );
  
  // Poll for results
  const operationLocation = response.headers.get('Operation-Location');
  // ... handle async result
}
```

**Pricing**:
- Free: 5,000 requests/month
- After: $1 per 1,000 requests

**Languages**: 120+ languages

---

## Multilingual Support

### Currently Supported Languages

The app now recognizes ingredients in:
- 🇬🇧 English
- 🇫🇷 French
- 🇪🇸 Spanish
- 🇩🇪 German
- 🇸🇦 Arabic
- 🇨🇳 Chinese

### How It Works

1. **OCR extracts text** from image (any language)
2. **Pattern matching** searches for keywords in all supported languages
3. **Warnings generated** based on matches

### Adding More Languages

Edit `src/services/ingredientDatabase.js`:

```javascript
export const ALLERGENS = {
  peanuts: {
    en: ['peanut', 'groundnut'],
    fr: ['arachide', 'cacahuète'],
    it: ['arachide'],  // Add Italian
    pt: ['amendoim'],  // Add Portuguese
    // ... add more
  }
};
```

---

## Testing

### Test with Mock Data

The app currently uses mock data. Test by:
1. Open app
2. Set preferences (e.g., "Gluten Free")
3. Take any photo
4. See mock warnings

### Test with Real OCR

After integrating an API:
1. Take photo of actual food package
2. Check if text is extracted correctly
3. Verify warnings match ingredients

---

## Improving Accuracy

### 1. Better Image Quality

```javascript
const result = await ImagePicker.launchCameraAsync({
  quality: 1.0,  // Maximum quality
  base64: true,
  exif: false
});
```

### 2. Image Preprocessing

Add image enhancement before OCR:

```bash
npm install react-native-image-manipulator
```

```javascript
import * as ImageManipulator from 'expo-image-manipulator';

// Enhance contrast and brightness
const enhanced = await ImageManipulator.manipulateAsync(
  imageData.uri,
  [
    { resize: { width: 1000 } },
    { rotate: 0 },
    { flip: ImageManipulator.FlipType.Horizontal }
  ],
  { compress: 0.9, format: ImageManipulator.SaveFormat.JPEG }
);
```

### 3. AI-Powered Analysis

Use GPT-4 Vision or similar to understand context:

```javascript
async function analyzeWithAI(extractedText, imageBase64) {
  const response = await fetch('https://api.openai.com/v1/chat/completions', {
    method: 'POST',
    headers: {
      'Authorization': `Bearer YOUR_OPENAI_KEY`,
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      model: 'gpt-4-vision-preview',
      messages: [{
        role: 'user',
        content: [
          { type: 'text', text: 'List all ingredients and additives in this food label' },
          { type: 'image_url', image_url: { url: `data:image/jpeg;base64,${imageBase64}` }}
        ]
      }]
    })
  });
  
  return await response.json();
}
```

---

## Cost Comparison

| Service | Free Tier | After Free | Languages | Accuracy |
|---------|-----------|------------|-----------|----------|
| Google Vision | 1,000/month | $1.50/1k | 50+ | ⭐⭐⭐⭐⭐ |
| Azure Vision | 5,000/month | $1/1k | 120+ | ⭐⭐⭐⭐⭐ |
| Tesseract.js | Unlimited | Free | 100+ | ⭐⭐⭐ |
| AWS Textract | 1,000/month | $1.50/1k | 50+ | ⭐⭐⭐⭐ |

---

## Next Steps

1. Choose an OCR service
2. Get API key
3. Uncomment the relevant code in `aiService.js`
4. Test with real food packages
5. Expand ingredient database as needed
6. Add more languages if required

## Support

For issues or questions, check:
- Google Vision: https://cloud.google.com/vision/docs
- Tesseract.js: https://tesseract.projectnaptha.com/
- Azure Vision: https://docs.microsoft.com/azure/cognitive-services/computer-vision/
