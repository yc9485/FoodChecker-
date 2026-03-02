package com.foodscanner.app.data

data class ScanResult(
    val detectedText: String,
    val warnings: List<Warning>,
    val detectedIngredients: List<String>
)

data class Warning(
    val type: String,
    val message: String,
    val severity: String // "high", "medium", "low"
)
