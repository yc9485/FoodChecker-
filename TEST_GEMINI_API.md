# Testing Gemini API

## Current Configuration

The app is now configured to use:
- **Endpoint**: `https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent`
- **Method**: POST
- **Content-Type**: application/json

## How to Get Your API Key

1. Go to: **https://aistudio.google.com/app/apikey**
2. Click "Create API key"
3. Select "Create API key in new project"
4. Copy the key (starts with "AIza...")

## Testing Steps

1. Open the Food Scanner app
2. Go to Preferences
3. Scroll to "AI-Powered OCR"
4. Check "Use AI OCR"
5. Paste your API key
6. Click "Continue to Scanner"
7. Take a photo or select from gallery
8. Check the "Recognized Text" section for:
   - Actual OCR results = API working!
   - Error message = API issue (see below)

## Common Error Messages

### "Model not found" or "404"
- The model name might be wrong
- Try these alternatives:
  - `gemini-pro-vision` (older model)
  - `gemini-1.5-pro` (pro version)
  - Check latest model names at: https://ai.google.dev/models/gemini

### "Invalid API key" or "401"
- API key is incorrect
- Get a fresh key from: https://aistudio.google.com/app/apikey
- Make sure you copied the entire key

### "API access forbidden" or "403"
- Gemini API not enabled for your project
- Go to: https://console.cloud.google.com
- Enable "Generative Language API"

### "Bad Request" or "400"
- Request format might be wrong
- This is a code issue, not your fault
- Try disabling AI OCR and using ML Kit

## Alternative: Test with curl

You can test your API key directly:

```bash
curl "https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key=YOUR_API_KEY" \
  -H 'Content-Type: application/json' \
  -d '{
    "contents": [{
      "parts": [{
        "text": "Hello, test"
      }]
    }]
  }'
```

Replace `YOUR_API_KEY` with your actual key.

If this works, the API key is valid!

## What the App Sends

The app sends this JSON structure:

```json
{
  "contents": [{
    "parts": [
      {
        "text": "Analyze this food package image..."
      },
      {
        "inline_data": {
          "mime_type": "image/jpeg",
          "data": "base64_encoded_image_data"
        }
      }
    ]
  }]
}
```

## Next Steps

After installing the updated APK:
1. Try scanning with AI OCR enabled
2. Check the "Recognized Text" section
3. If you see an error, share the exact error message
4. We can then fix the specific issue

## ML Kit Alternative

If Gemini API continues to have issues:
- Uncheck "Use AI OCR" in Preferences
- ML Kit works offline and doesn't need an API key
- It supports Latin (English, Swedish, French, German, Spanish) and Chinese scripts
