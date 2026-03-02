package com.foodscanner.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.foodscanner.app.analyzer.IngredientAnalyzer
import com.foodscanner.app.data.PreferencesManager
import com.foodscanner.app.data.ScanResult
import com.foodscanner.app.ocr.TextRecognizer
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    apiKey: String,
    onNavigateToResults: (ScanResult) -> Unit,
    onNavigateToPreferences: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val apiKeyManager = remember { com.foodscanner.app.data.ApiKeyManager(context) }
    val useAiOcr by apiKeyManager.useAiOcr.collectAsState(initial = false)
    
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    
    var isProcessing by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }
    
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            isProcessing = true
            scope.launch {
                try {
                    val recognizedText = if (useAiOcr && apiKey.isNotEmpty()) {
                        // Use AI OCR - no fallback, show actual error
                        val geminiService = com.foodscanner.app.ai.GeminiService(apiKey)
                        geminiService.analyzeImage(bitmap)
                    } else {
                        // Use ML Kit OCR
                        val textRecognizer = TextRecognizer(context)
                        textRecognizer.recognizeText(bitmap)
                    }
                    
                    val preferencesManager = PreferencesManager(context)
                    val preferences = preferencesManager.userPreferencesFlow.first()
                    
                    val analyzer = IngredientAnalyzer()
                    val result = analyzer.analyzeIngredients(recognizedText, preferences)
                    
                    ResultsHolder.currentResult = result
                    onNavigateToResults(result)
                } catch (e: Exception) {
                    errorMessage = "Error processing image: ${e.message}"
                } finally {
                    isProcessing = false
                }
            }
        }
    }
    
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            isProcessing = true
            scope.launch {
                try {
                    val recognizedText = if (useAiOcr && apiKey.isNotEmpty()) {
                        // Use AI OCR - no fallback, show actual error
                        val geminiService = com.foodscanner.app.ai.GeminiService(apiKey)
                        val bitmap = android.provider.MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
                        geminiService.analyzeImage(bitmap)
                    } else {
                        // Use ML Kit OCR
                        val textRecognizer = TextRecognizer(context)
                        textRecognizer.recognizeTextFromUri(uri)
                    }
                    
                    val preferencesManager = PreferencesManager(context)
                    val preferences = preferencesManager.userPreferencesFlow.first()
                    
                    val analyzer = IngredientAnalyzer()
                    val result = analyzer.analyzeIngredients(recognizedText, preferences)
                    
                    ResultsHolder.currentResult = result
                    onNavigateToResults(result)
                } catch (e: Exception) {
                    errorMessage = "Error processing image: ${e.message}"
                } finally {
                    isProcessing = false
                }
            }
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan Food Package") }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            if (isProcessing) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(if (useAiOcr && apiKey.isNotEmpty()) "Analyzing with AI..." else "Processing image...")
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Take a photo or select from gallery",
                        style = MaterialTheme.typography.titleMedium
                    )
                    
                    if (!hasCameraPermission) {
                        Button(
                            onClick = {
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Grant Camera Permission")
                        }
                    } else {
                        Button(
                            onClick = { cameraLauncher.launch(null) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Take Photo")
                        }
                    }
                    
                    Button(
                        onClick = { galleryLauncher.launch("image/*") },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Choose from Gallery")
                    }
                    
                    OutlinedButton(
                        onClick = onNavigateToPreferences,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Change Preferences")
                    }
                    
                    errorMessage?.let { error ->
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

// Simple holder for passing data between screens
object ResultsHolder {
    var currentResult: ScanResult? = null
}
