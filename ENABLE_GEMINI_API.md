# How to Enable Gemini API

The "Model not found" error usually means the Generative Language API is not enabled for your project.

## Step-by-Step Fix

### Step 1: Go to Google Cloud Console
Visit: **https://console.cloud.google.com/apis/library**

### Step 2: Sign In
- Sign in with the same Google account you used to create the API key

### Step 3: Find Your Project
- At the top of the page, click the project dropdown
- Select the project where you created your API key
- (If you don't see a project, create one first)

### Step 4: Enable the API
1. In the search box, type: **Generative Language API**
2. Click on "Generative Language API" in the results
3. Click the blue **"ENABLE"** button
4. Wait a few seconds for it to enable

### Step 5: Verify
- You should see "API enabled" message
- The button should now say "MANAGE" instead of "ENABLE"

### Step 6: Test in App
1. Open Food Scanner app
2. Go to Preferences
3. Make sure "Use AI OCR" is checked
4. Your API key should still be there
5. Click "Continue to Scanner"
6. Try scanning again

## Alternative: Create New API Key with API Enabled

If the above doesn't work:

1. Go to: **https://aistudio.google.com/app/apikey**
2. Click "Create API key"
3. Select "Create API key in new project" (this auto-enables the API)
4. Copy the new key
5. Paste it in the app

## Check if API is Enabled

Visit: **https://console.cloud.google.com/apis/dashboard**
- You should see "Generative Language API" in the list
- Status should be "Enabled"

## Common Issues

### "I don't see Generative Language API"
- Try searching for: "Gemini API" or "AI Platform"
- Or go directly to: https://console.cloud.google.com/marketplace/product/google/generativelanguage.googleapis.com

### "Enable button is grayed out"
- You might not have permission
- Try creating a new project
- Or use a different Google account

### "Still getting model not found"
- Wait 1-2 minutes after enabling (propagation delay)
- Try creating a fresh API key
- Make sure you're using the same Google account

## What the App is Trying to Use

Current configuration:
- **Model**: gemini-1.5-flash-latest
- **Endpoint**: https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent
- **API**: Generative Language API

## If Nothing Works

The app has ML Kit OCR as a backup:
1. Go to Preferences
2. Uncheck "Use AI OCR"
3. Click "Continue to Scanner"
4. ML Kit will work offline without any API key
