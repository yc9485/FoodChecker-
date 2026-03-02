package com.foodscanner.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class PreferencesManager(private val context: Context) {
    
    companion object {
        private val ALLERGENS_KEY = stringSetPreferencesKey("allergens")
        private val ADDITIVES_KEY = stringSetPreferencesKey("additives")
        private val GLUTEN_FREE_KEY = booleanPreferencesKey("gluten_free")
        private val LACTOSE_FREE_KEY = booleanPreferencesKey("lactose_free")
        private val VEGAN_KEY = booleanPreferencesKey("vegan")
    }
    
    val userPreferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { preferences ->
        UserPreferences(
            allergens = preferences[ALLERGENS_KEY] ?: emptySet(),
            additives = preferences[ADDITIVES_KEY] ?: emptySet(),
            isGlutenFree = preferences[GLUTEN_FREE_KEY] ?: false,
            isLactoseFree = preferences[LACTOSE_FREE_KEY] ?: false,
            isVegan = preferences[VEGAN_KEY] ?: false
        )
    }
    
    suspend fun updatePreferences(
        allergens: Set<String>,
        additives: Set<String>,
        isGlutenFree: Boolean,
        isLactoseFree: Boolean,
        isVegan: Boolean
    ) {
        context.dataStore.edit { preferences ->
            preferences[ALLERGENS_KEY] = allergens
            preferences[ADDITIVES_KEY] = additives
            preferences[GLUTEN_FREE_KEY] = isGlutenFree
            preferences[LACTOSE_FREE_KEY] = isLactoseFree
            preferences[VEGAN_KEY] = isVegan
        }
    }
}
