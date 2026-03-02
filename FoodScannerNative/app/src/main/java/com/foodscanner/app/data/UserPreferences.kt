package com.foodscanner.app.data

data class UserPreferences(
    val allergens: Set<String> = emptySet(),
    val additives: Set<String> = emptySet(),
    val isGlutenFree: Boolean = false,
    val isLactoseFree: Boolean = false,
    val isVegan: Boolean = false
)
