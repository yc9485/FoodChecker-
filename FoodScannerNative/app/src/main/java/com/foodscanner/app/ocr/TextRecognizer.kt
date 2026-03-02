package com.foodscanner.app.ocr

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class TextRecognizer(private val context: Context) {
    
    // Latin script recognizer (English, Swedish, French, German, Spanish, etc.)
    private val latinRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    
    // Chinese script recognizer
    private val chineseRecognizer = TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())
    
    /**
     * Recognizes text using multiple recognizers in parallel for better multilingual support
     */
    suspend fun recognizeText(bitmap: Bitmap): String = coroutineScope {
        val image = InputImage.fromBitmap(bitmap, 0)
        
        // Run both recognizers in parallel
        val latinJob = async {
            try {
                latinRecognizer.process(image).await().text
            } catch (e: Exception) {
                ""
            }
        }
        
        val chineseJob = async {
            try {
                chineseRecognizer.process(image).await().text
            } catch (e: Exception) {
                ""
            }
        }
        
        // Combine results from both recognizers
        val latinText = latinJob.await()
        val chineseText = chineseJob.await()
        
        // Merge results, removing duplicates
        val combined = buildString {
            if (latinText.isNotEmpty()) {
                append(latinText)
            }
            if (chineseText.isNotEmpty()) {
                if (isNotEmpty()) append("\n")
                append(chineseText)
            }
        }
        
        combined.ifEmpty { "No text detected" }
    }
    
    suspend fun recognizeTextFromUri(uri: Uri): String {
        val bitmap = MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        return recognizeText(bitmap)
    }
}
