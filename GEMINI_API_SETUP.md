# How to Get a Free Gemini API Key

The app now supports AI-powered OCR using Google's Gemini API for better accuracy and multilingual support!

## Why Use AI OCR?

- **Better accuracy** - Gemini Vision can understand context and extract ingredients more reliably
- **True multilingual support** - Works with Chinese, Swedish, English, and many other languages simultaneously
- **Intelligent analysis** - AI understands ingredient lists even with complex formatting
- **Free tier** - Google provides generous free quota (15 requests per minute, 1500 per day)

## Getting Your Free API Key

### Step 1: Visit Google AI Studio
Go to: **https://aistudio.google.com/app/apikey**

### Step 2: Sign In
- Click "Get API key" or "Create API key"
- Sign in with your Google account

### Step 3: Create API Key
1. Click "Create API key" button
2. Select "Create API key in new project" (or use existing project)
3. Copy the API key (starts with "AIza...")

**Important**: Make sure to enable the Gemini API for your project!

### Step 4: Add to App
1. Open the Food Scanner app
2. On the Preferences screen, scroll down to "AI-Powered OCR"
3. Check "Use AI OCR"
4. Paste your API key
5. Click "Continue to Scanner"

## Free Tier Limits

Google's free tier includes:
- **15 requests per minute**
- **1,500 requests per day**
- **1 million tokens per month**

This is more than enough for personal use!

## How It Works

When AI OCR is enabled:
1. You take a photo of the food package
2. Image is sent to Gemini API (requires internet)
3. AI analyzes the image and extracts ALL text
4. AI identifies ingredients, allergens, and additives
5. Results are analyzed against your preferences
6. Warnings are displayed

## Comparison: ML Kit vs Gemini AI

### ML Kit (Default - No API Key)
- ✅ Works offline
- ✅ Fast processing
- ✅ No API key needed
- ✅ Free forever
- ⚠️ Latin and Chinese scripts only
- ⚠️ Less accurate with complex layouts
- ⚠️ Struggles with small text

### Gemini AI (Optional - Requires API Key)
- ✅ Much better accuracy
- ✅ All languages supported
- ✅ Understands context
- ✅ Handles complex layouts
- ✅ Free tier available
- ⚠️ Requires internet connection
- ⚠️ Slightly slower (API call)
- ⚠️ Daily limits (1500 requests)

## Privacy & Security

- Your API key is stored locally on your device
- Images are sent to Google's servers for processing
- Google's privacy policy applies: https://policies.google.com/privacy
- You can disable AI OCR anytime to use offline ML Kit instead

## Troubleshooting

### "Error: API returned 400"
- Check that your API key is correct
- Make sure you copied the entire key (starts with "AIza...")

### "Error: API returned 429"
- You've exceeded the free tier limits
- Wait a few minutes or use ML Kit instead

### "Error analyzing image"
- Check your internet connection
- Try again with a clearer photo
- Disable AI OCR to use offline ML Kit

### API Key Not Saving
- Make sure you clicked "Continue to Scanner" after entering the key
- The key is saved automatically when you navigate to scanner

## Cost Information

The Gemini API is **free** for personal use with the limits mentioned above.

If you need more:
- Pay-as-you-go pricing starts at $0.00025 per image
- Still very affordable for occasional use
- Most users will never exceed free tier

## Example API Key Format

Your API key should look like this:
```
AIzaSyD1234567890abcdefghijklmnopqrstuvwxyz
```

## Support

For API key issues, visit:
- Google AI Studio: https://ai.google.dev
- Documentation: https://ai.google.dev/docs
- Pricing: https://ai.google.dev/pricing

## Recommendation

For best results:
1. **Start with ML Kit** (no setup required)
2. **If OCR quality is poor**, get a Gemini API key
3. **Enable AI OCR** for important scans
4. **Use ML Kit** for quick offline scans

Both options are free and work great!
