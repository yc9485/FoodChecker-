package com.foodscanner.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.foodscanner.app.ui.screens.PreferencesScreen
import com.foodscanner.app.ui.screens.ScannerScreen
import com.foodscanner.app.ui.screens.ResultsScreen
import com.foodscanner.app.ui.theme.FoodScannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodScannerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FoodScannerApp()
                }
            }
        }
    }
}

@Composable
fun FoodScannerApp() {
    val navController = rememberNavController()
    var apiKey by remember { mutableStateOf("") }
    
    NavHost(navController = navController, startDestination = "preferences") {
        composable("preferences") {
            PreferencesScreen(
                onNavigateToScanner = { key ->
                    apiKey = key
                    navController.navigate("scanner")
                }
            )
        }
        composable("scanner") {
            ScannerScreen(
                apiKey = apiKey,
                onNavigateToResults = { result ->
                    navController.navigate("results")
                },
                onNavigateToPreferences = { navController.navigate("preferences") }
            )
        }
        composable("results") {
            ResultsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
