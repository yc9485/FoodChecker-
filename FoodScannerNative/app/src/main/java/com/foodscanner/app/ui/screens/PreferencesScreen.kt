package com.foodscanner.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.foodscanner.app.data.PreferencesManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreferencesScreen(onNavigateToScanner: (String) -> Unit) {
    val context = LocalContext.current
    val preferencesManager = remember { PreferencesManager(context) }
    val apiKeyManager = remember { com.foodscanner.app.data.ApiKeyManager(context) }
    val scope = rememberCoroutineScope()
    
    val userPreferences by preferencesManager.userPreferencesFlow.collectAsState(
        initial = com.foodscanner.app.data.UserPreferences()
    )
    
    val savedApiKey by apiKeyManager.geminiApiKey.collectAsState(initial = "")
    val useAiOcr by apiKeyManager.useAiOcr.collectAsState(initial = false)
    
    var selectedAllergens by remember { mutableStateOf(userPreferences.allergens) }
    var selectedAdditives by remember { mutableStateOf(userPreferences.additives) }
    var isGlutenFree by remember { mutableStateOf(userPreferences.isGlutenFree) }
    var isLactoseFree by remember { mutableStateOf(userPreferences.isLactoseFree) }
    var isVegan by remember { mutableStateOf(userPreferences.isVegan) }
    var apiKey by remember { mutableStateOf("") }
    var useAi by remember { mutableStateOf(false) }
    
    LaunchedEffect(userPreferences, savedApiKey, useAiOcr) {
        selectedAllergens = userPreferences.allergens
        selectedAdditives = userPreferences.additives
        isGlutenFree = userPreferences.isGlutenFree
        isLactoseFree = userPreferences.isLactoseFree
        isVegan = userPreferences.isVegan
        apiKey = savedApiKey
        useAi = useAiOcr
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Food Scanner Preferences") }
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
            Text(
                text = "Select Your Allergens",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            val allergensList = listOf(
                "peanuts", "milk", "eggs", "wheat", "soy",
                "treenuts", "fish", "shellfish", "sesame"
            )
            
            allergensList.forEach { allergen ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = selectedAllergens.contains(allergen),
                        onCheckedChange = { checked ->
                            selectedAllergens = if (checked) {
                                selectedAllergens + allergen
                            } else {
                                selectedAllergens - allergen
                            }
                        }
                    )
                    Text(
                        text = allergen.replaceFirstChar { it.uppercase() },
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Select Additives to Avoid",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            val additivesList = listOf("E621", "E102", "E211", "E110", "E951")
            
            additivesList.forEach { additive ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = selectedAdditives.contains(additive),
                        onCheckedChange = { checked ->
                            selectedAdditives = if (checked) {
                                selectedAdditives + additive
                            } else {
                                selectedAdditives - additive
                            }
                        }
                    )
                    Text(
                        text = additive,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Dietary Preferences",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isGlutenFree,
                    onCheckedChange = { isGlutenFree = it }
                )
                Text(
                    text = "Gluten-Free",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isLactoseFree,
                    onCheckedChange = { isLactoseFree = it }
                )
                Text(
                    text = "Lactose-Free",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isVegan,
                    onCheckedChange = { isVegan = it }
                )
                Text(
                    text = "Vegan",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            HorizontalDivider()
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "AI-Powered OCR (Optional)",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Text(
                text = "Use Google Gemini AI for better OCR and multilingual support",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = useAi,
                    onCheckedChange = { useAi = it }
                )
                Text(
                    text = "Use AI OCR (requires API key)",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            
            if (useAi) {
                OutlinedTextField(
                    value = apiKey,
                    onValueChange = { apiKey = it },
                    label = { Text("Gemini API Key") },
                    placeholder = { Text("AIza...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    singleLine = true
                )
                
                Text(
                    text = "Get free API key at: ai.google.dev",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    scope.launch {
                        preferencesManager.updatePreferences(
                            allergens = selectedAllergens,
                            additives = selectedAdditives,
                            isGlutenFree = isGlutenFree,
                            isLactoseFree = isLactoseFree,
                            isVegan = isVegan
                        )
                        apiKeyManager.saveGeminiApiKey(apiKey)
                        apiKeyManager.setUseAiOcr(useAi)
                        onNavigateToScanner(apiKey)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Continue to Scanner")
            }
        }
    }
}
