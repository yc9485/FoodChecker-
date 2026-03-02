package com.foodscanner.app.analyzer

import com.foodscanner.app.data.ScanResult
import com.foodscanner.app.data.UserPreferences
import com.foodscanner.app.data.Warning

class IngredientAnalyzer {
    
    fun analyzeIngredients(text: String, preferences: UserPreferences): ScanResult {
        val textLower = text.lowercase()
        val warnings = mutableListOf<Warning>()
        val detectedIngredients = mutableListOf<String>()
        
        // Check for allergens
        preferences.allergens.forEach { allergen ->
            val keywords = IngredientDatabase.ALLERGENS[allergen] ?: emptyList()
            keywords.forEach { keyword ->
                if (textLower.contains(keyword.lowercase())) {
                    warnings.add(
                        Warning(
                            type = "allergen",
                            message = "Contains $allergen (found: $keyword)",
                            severity = "high"
                        )
                    )
                    detectedIngredients.add("$allergen ($keyword)")
                }
            }
        }
        
        // Check for additives
        preferences.additives.forEach { additiveCode ->
            val additive = IngredientDatabase.ADDITIVES[additiveCode]
            additive?.keywords?.forEach { keyword ->
                if (textLower.contains(keyword.lowercase())) {
                    warnings.add(
                        Warning(
                            type = "additive",
                            message = "Contains ${additive.name}",
                            severity = "medium"
                        )
                    )
                    detectedIngredients.add("${additive.name} ($keyword)")
                }
            }
        }
        
        // Check for gluten-free
        if (preferences.isGlutenFree) {
            val glutenKeywords = IngredientDatabase.ALLERGENS["wheat"] ?: emptyList()
            glutenKeywords.forEach { keyword ->
                if (textLower.contains(keyword.lowercase())) {
                    warnings.add(
                        Warning(
                            type = "dietary",
                            message = "Contains gluten (found: $keyword)",
                            severity = "high"
                        )
                    )
                    detectedIngredients.add("Gluten ($keyword)")
                }
            }
        }
        
        // Check for lactose-free
        if (preferences.isLactoseFree) {
            val lactoseKeywords = IngredientDatabase.ALLERGENS["milk"] ?: emptyList()
            lactoseKeywords.forEach { keyword ->
                if (textLower.contains(keyword.lowercase())) {
                    warnings.add(
                        Warning(
                            type = "dietary",
                            message = "Contains lactose/dairy (found: $keyword)",
                            severity = "high"
                        )
                    )
                    detectedIngredients.add("Lactose/Dairy ($keyword)")
                }
            }
        }
        
        // Check for vegan
        if (preferences.isVegan) {
            val animalProducts = listOf(
                "milk", "eggs", "honey", "gelatin", "whey", "casein",
                "lait", "œuf", "miel", "gélatine",
                "leche", "huevo", "miel", "gelatina",
                "milch", "ei", "honig", "gelatine",
                "mjölk", "ägg", "honung", "gelatin"
            )
            animalProducts.forEach { product ->
                if (textLower.contains(product)) {
                    warnings.add(
                        Warning(
                            type = "dietary",
                            message = "Not vegan (contains: $product)",
                            severity = "high"
                        )
                    )
                    detectedIngredients.add("Animal product ($product)")
                }
            }
        }
        
        return ScanResult(
            detectedText = text,
            warnings = warnings.distinctBy { it.message },
            detectedIngredients = detectedIngredients.distinct()
        )
    }
}
