package com.foodscanner.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(onNavigateBack: () -> Unit) {
    val result = ResultsHolder.currentResult
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan Results") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            if (result == null) {
                Text("No scan results available")
            } else {
                // Warnings section
                if (result.warnings.isNotEmpty()) {
                    Text(
                        text = "⚠️ Warnings (${result.warnings.size})",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    result.warnings.forEach { warning ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when (warning.severity) {
                                    "high" -> Color(0xFFFFEBEE)
                                    "medium" -> Color(0xFFFFF3E0)
                                    else -> Color(0xFFF1F8E9)
                                }
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = warning.type.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = when (warning.severity) {
                                        "high" -> Color(0xFFC62828)
                                        "medium" -> Color(0xFFE65100)
                                        else -> Color(0xFF558B2F)
                                    }
                                )
                                Text(
                                    text = warning.message,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                } else {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFE8F5E9)
                        )
                    ) {
                        Text(
                            text = "✓ No warnings found! This product appears safe based on your preferences.",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Detected ingredients section
                Text(
                    text = "Detected Ingredients",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                if (result.detectedIngredients.isNotEmpty()) {
                    result.detectedIngredients.forEach { ingredient ->
                        Text(
                            text = "• $ingredient",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                } else {
                    Text(
                        text = "No concerning ingredients detected",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Detected text section
                Text(
                    text = "Recognized Text",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = result.detectedText.ifEmpty { "No text detected" },
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = onNavigateBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Scan Another Product")
                }
            }
        }
    }
}
