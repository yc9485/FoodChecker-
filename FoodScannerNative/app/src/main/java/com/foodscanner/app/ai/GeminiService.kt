package com.foodscanner.app.ai

import android.graphics.Bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL
import android.util.Base64

class GeminiService(private val apiKey: String) {
    
    companion object {
        // Using Gemini 2.5 Flash - current stable model
        private const val API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent"
    }
    
    /**
     * Analyzes food package image using Gemini Vision API
     * Returns detected ingredients text
     */
    suspend fun analyzeImage(bitmap: Bitmap): String = withContext(Dispatchers.IO) {
        try {
            // Convert bitmap to base64
            val base64Image = bitmapToBase64(bitmap)
            
            // Create request body with correct format for Gemini 1.5
            val requestBody = createRequestBodyV1(base64Image)
            
            // Make API call
            val url = URL("$API_URL?key=$apiKey")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true
            connection.connectTimeout = 30000
            connection.readTimeout = 30000
            
            // Send request
            connection.outputStream.use { os ->
                os.write(requestBody.toByteArray())
            }
            
            // Read response
            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val response = connection.inputStream.bufferedReader().use { it.readText() }
                parseResponse(response)
            } else {
                val error = connection.errorStream?.bufferedReader()?.use { it.readText() } ?: "Unknown error"
                
                // Provide helpful error messages
                val errorMsg = parseErrorMessage(error)
                when (responseCode) {
                    400 -> "Bad Request: $errorMsg"
                    401 -> "Invalid API key: $errorMsg"
                    403 -> "API Forbidden: $errorMsg\n\nPlease enable Generative Language API at:\nconsole.cloud.google.com"
                    404 -> "Model not found: $errorMsg\n\nTried: gemini-1.5-flash-latest\n\nPlease check if Generative Language API is enabled at:\nconsole.cloud.google.com/apis/library"
                    429 -> "Rate limit exceeded: $errorMsg"
                    else -> "API Error ($responseCode): $errorMsg"
                }
            }
        } catch (e: java.net.SocketTimeoutException) {
            "Connection timeout. Please check your internet connection."
        } catch (e: java.net.UnknownHostException) {
            "No internet connection. Please check your network."
        } catch (e: Exception) {
            "Error: ${e.message ?: "Unknown error occurred"}"
        }
    }
    
    private fun bitmapToBase64(bitmap: Bitmap): String {
        // Resize if too large (Gemini supports up to 4MB)
        val maxSize = 1024
        val resized = if (bitmap.width > maxSize || bitmap.height > maxSize) {
            val ratio = minOf(maxSize.toFloat() / bitmap.width, maxSize.toFloat() / bitmap.height)
            Bitmap.createScaledBitmap(
                bitmap,
                (bitmap.width * ratio).toInt(),
                (bitmap.height * ratio).toInt(),
                true
            )
        } else {
            bitmap
        }
        
        val outputStream = ByteArrayOutputStream()
        resized.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
        val byteArray = outputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.NO_WRAP)
    }
    
    private fun createRequestBodyV1(base64Image: String): String {
        val json = JSONObject()
        
        val contents = JSONArray()
        val content = JSONObject()
        val parts = JSONArray()
        
        // Add text part
        val textPart = JSONObject()
        textPart.put("text", """
            Analyze this food package image and extract ALL text and ingredient information.
            
            Please provide:
            1. Complete ingredients list (in original language - English, Chinese, Swedish, etc.)
            2. Identify allergens: milk, eggs, peanuts, tree nuts, soy, wheat/gluten, fish, shellfish, sesame
            3. Identify food additives: E-numbers (E621, E102, E211, E110, E951, etc.)
            4. Note animal products for vegan check
            
            Extract ALL visible text from the package.
            Include text in ALL languages present.
            Be thorough and detailed.
        """.trimIndent())
        parts.put(textPart)
        
        // Add image part with correct format for v1 API
        val imagePart = JSONObject()
        val inlineData = JSONObject()
        inlineData.put("mime_type", "image/jpeg")
        inlineData.put("data", base64Image)
        imagePart.put("inline_data", inlineData)
        parts.put(imagePart)
        
        content.put("parts", parts)
        contents.put(content)
        json.put("contents", contents)
        
        return json.toString()
    }
    
    private fun parseErrorMessage(error: String): String {
        return try {
            val json = JSONObject(error)
            val errorObj = json.optJSONObject("error")
            errorObj?.optString("message") ?: error.take(200)
        } catch (e: Exception) {
            error.take(200)
        }
    }
    
    private fun parseResponse(response: String): String {
        return try {
            val json = JSONObject(response)
            val candidates = json.getJSONArray("candidates")
            if (candidates.length() > 0) {
                val candidate = candidates.getJSONObject(0)
                val content = candidate.getJSONObject("content")
                val parts = content.getJSONArray("parts")
                if (parts.length() > 0) {
                    val part = parts.getJSONObject(0)
                    part.getString("text")
                } else {
                    "No text in response"
                }
            } else {
                "No candidates in response"
            }
        } catch (e: Exception) {
            "Error parsing response: ${e.message}"
        }
    }
}
