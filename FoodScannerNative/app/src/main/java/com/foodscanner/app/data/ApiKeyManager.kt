package com.foodscanner.app.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.apiKeyDataStore by preferencesDataStore(name = "api_keys")

class ApiKeyManager(private val context: Context) {
    
    companion object {
        private val GEMINI_API_KEY = stringPreferencesKey("gemini_api_key")
        private val USE_AI_OCR = stringPreferencesKey("use_ai_ocr")
    }
    
    val geminiApiKey: Flow<String> = context.apiKeyDataStore.data.map { preferences ->
        preferences[GEMINI_API_KEY] ?: ""
    }
    
    val useAiOcr: Flow<Boolean> = context.apiKeyDataStore.data.map { preferences ->
        preferences[USE_AI_OCR]?.toBoolean() ?: false
    }
    
    suspend fun saveGeminiApiKey(apiKey: String) {
        context.apiKeyDataStore.edit { preferences ->
            preferences[GEMINI_API_KEY] = apiKey
        }
    }
    
    suspend fun setUseAiOcr(useAi: Boolean) {
        context.apiKeyDataStore.edit { preferences ->
            preferences[USE_AI_OCR] = useAi.toString()
        }
    }
}
