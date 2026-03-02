# AI-Powered OCR Features

## What's New

The Food Scanner app now supports **two OCR modes**:

### 1. ML Kit OCR (Default - No Setup)
- Works offline
- Fast and free
- Supports Latin (English, Swedish, French, German, Spanish) and Chinese scripts
- Good for most use cases

### 2. Gemini AI OCR (Optional - Better Accuracy)
- Requires free API key from Google
- Much better accuracy
- True multilingual support (all languages)
- Understands context and complex layouts
- Free tier: 1,500 requests per day

## How to Enable AI OCR

1. Open the app
2. On Preferences screen, scroll to "AI-Powered OCR (Optional)"
3. Check "Use AI OCR"
4. Enter your Gemini API key (get free at: ai.google.dev)
5. Click "Continue to Scanner"

## When to Use Each Mode

### Use ML Kit (Default) When:
- You want offline scanning
- You need fast results
- You're scanning simple ingredient lists
- You don't want to set up an API key

### Use Gemini AI When:
- OCR accuracy is poor with ML Kit
- Package has complex layout or small text
- Multiple languages on same package
- You want the best possible results

## Features Comparison

| Feature | ML Kit | Gemini AI |
|---------|--------|-----------|
| Accuracy | Good | Excellent |
| Speed | Fast | Medium |
| Offline | ✅ Yes | ❌ No |
| Setup | None | API key |
| Languages | Latin + Chinese | All |
| Context Understanding | Basic | Advanced |
| Small Text | Struggles | Better |
| Complex Layouts | Struggles | Better |
| Cost | Free | Free (with limits) |

## What Gemini AI Can Do Better

1. **Multilingual Detection**: Detects text in multiple languages simultaneously
2. **Context Understanding**: Understands ingredient lists even with unusual formatting
3. **Small Text**: Better at reading tiny print
4. **Curved Surfaces**: Handles distorted text better
5. **Smart Extraction**: Focuses on ingredient information automatically

## Example Prompt Sent to AI

When you scan with AI OCR, the app sends this prompt:

```
Analyze this food package image and extract ALL ingredient information.

Please provide:
1. Complete ingredients list (in original language)
2. Identify any allergens (milk, eggs, peanuts, tree nuts, soy, wheat/gluten, fish, shellfish, sesame)
3. Identify any food additives (E-numbers like E621, E102, E211, etc.)
4. Note if it contains animal products (for vegan check)

Format your response as plain text with clear sections.
Include text in ALL languages visible on the package (English, Chinese, Swedish, etc.).
Be thorough and extract everything visible.
```

## Privacy

- **ML Kit**: All processing happens on your device, no data sent anywhere
- **Gemini AI**: Images are sent to Google's servers for processing
  - Google's privacy policy applies
  - Images are not stored permanently
  - Used only for OCR processing

## Switching Between Modes

You can switch anytime:
1. Go back to Preferences screen
2. Toggle "Use AI OCR" on/off
3. Changes take effect immediately

## Cost

Both modes are **completely free**:
- **ML Kit**: Free forever, no limits
- **Gemini AI**: Free tier includes 1,500 requests/day (more than enough for personal use)

## Technical Details

### ML Kit Implementation
```kotlin
// Runs two recognizers in parallel
val latinRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
val chineseRecognizer = TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())

// Combines results
val latinText = latinRecognizer.process(image).await().text
val chineseText = chineseRecognizer.process(image).await().text
```

### Gemini AI Implementation
```kotlin
// Sends image to Gemini Vision API
val geminiService = GeminiService(apiKey)
val result = geminiService.analyzeImage(bitmap)

// Returns comprehensive ingredient analysis
```

## Troubleshooting

### AI OCR Not Working
- Check internet connection
- Verify API key is correct
- Check you haven't exceeded daily limits
- Try ML Kit mode instead

### ML Kit Not Detecting Text
- Improve lighting
- Get closer to text
- Ensure text is in focus
- Try AI OCR mode for better results

## Recommendations

**For most users**: Start with ML Kit (no setup required)

**Upgrade to AI OCR if**:
- You frequently scan packages with small text
- You need to scan packages in multiple languages
- ML Kit accuracy is not good enough
- You want the best possible results

Both modes work great - choose based on your needs!
