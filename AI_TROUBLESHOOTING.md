# AI OCR Troubleshooting Guide

## Common Issues and Solutions

### Issue: "Invalid API key" or "API key doesn't have permission"

**Solution:**
1. Go to https://aistudio.google.com/app/apikey
2. Create a new API key
3. Make sure the Gemini API is enabled for your project
4. Copy the ENTIRE key (starts with "AIza...")
5. Paste it in the app's Preferences screen

### Issue: "API endpoint not found" or "404 error"

**Cause:** The Gemini API model name or endpoint has changed.

**Solution:**
- The app now uses the latest endpoint automatically
- If you still see this error, disable AI OCR and use ML Kit instead
- Update the app to the latest version

### Issue: "Rate limit exceeded" or "429 error"

**Cause:** You've exceeded the free tier limits (15 requests/minute or 1,500/day)

**Solution:**
- Wait a few minutes before trying again
- Disable AI OCR temporarily and use ML Kit
- The app will automatically fall back to ML Kit when this happens

### Issue: "Connection timeout" or "No internet connection"

**Cause:** Network issues or slow connection

**Solution:**
- Check your internet connection
- Try again with better WiFi/data connection
- Use ML Kit OCR instead (works offline)

### Issue: AI OCR returns error but ML Kit works

**Good News:** The app automatically falls back to ML Kit when AI fails!

**What happens:**
1. App tries AI OCR first
2. If AI returns an error, it automatically uses ML Kit
3. You still get results, just from ML Kit instead

### Issue: "No text detected" with AI OCR

**Possible causes:**
- Image is too blurry or dark
- Text is too small
- Package has unusual layout

**Solutions:**
1. Take a clearer photo with better lighting
2. Get closer to the text
3. Try ML Kit OCR instead
4. Take multiple photos from different angles

## How to Switch to ML Kit

If AI OCR isn't working:

1. Go back to Preferences screen
2. Uncheck "Use AI OCR"
3. Click "Continue to Scanner"
4. ML Kit will be used instead (works offline)

## Automatic Fallback

The app now has **automatic fallback**:
- If AI OCR fails for any reason
- The app automatically uses ML Kit
- You'll see a message: "AI OCR failed... Falling back to ML Kit"
- Results are still displayed using ML Kit

## Getting Help with API Key

### Step 1: Visit Google AI Studio
https://aistudio.google.com/app/apikey

### Step 2: Create API Key
- Click "Create API key"
- Select "Create API key in new project"
- Copy the key

### Step 3: Enable Gemini API
If you get permission errors:
1. Go to https://console.cloud.google.com
2. Select your project
3. Go to "APIs & Services" > "Library"
4. Search for "Generative Language API"
5. Click "Enable"

### Step 4: Check Quota
1. Go to https://console.cloud.google.com
2. Select your project
3. Go to "APIs & Services" > "Quotas"
4. Check your Gemini API usage

## Error Messages Explained

| Error Message | Meaning | Solution |
|--------------|---------|----------|
| Invalid API key | Key is wrong or malformed | Re-enter the complete key |
| API key doesn't have permission | Gemini API not enabled | Enable API in Cloud Console |
| Rate limit exceeded | Too many requests | Wait or use ML Kit |
| Connection timeout | Network is slow | Check internet or use ML Kit |
| No internet connection | No network | Use ML Kit (works offline) |
| API endpoint not found | API changed | Update app or use ML Kit |

## Best Practices

1. **Start with ML Kit** - No setup, works offline, good for most cases
2. **Use AI for difficult scans** - Small text, multiple languages, complex layouts
3. **Keep API key safe** - Don't share your API key
4. **Monitor usage** - Check your quota at console.cloud.google.com
5. **Have fallback ready** - ML Kit always works as backup

## Still Having Issues?

If AI OCR continues to fail:
1. **Use ML Kit instead** - Uncheck "Use AI OCR" in Preferences
2. **Check API key** - Make sure it's correct and complete
3. **Verify internet** - AI requires internet, ML Kit doesn't
4. **Try different image** - Some images work better than others
5. **Update app** - Make sure you have the latest version

## Recommended Setup

For best experience:
- **Primary**: Use ML Kit (no setup, always works)
- **Backup**: Enable AI OCR for difficult scans
- **Automatic**: App falls back to ML Kit if AI fails

This way you always get results!
