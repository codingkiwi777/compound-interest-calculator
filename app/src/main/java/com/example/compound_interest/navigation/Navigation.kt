package com.example.compound_interest.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.compound_interest.models.HistoryItem
import com.example.compound_interest.screens.ChartTypeScreen
import com.example.compound_interest.screens.HistoryScreen
import com.example.compound_interest.screens.MainScreen
import com.example.compound_interest.screens.SettingsScreen

@Composable
fun MyApp() {
    val navController = rememberNavController()
    var selectedChartType by remember { mutableStateOf("bar") }
    var chartColor by remember { mutableStateOf(Color(0xFF4DD0E1)) }
    val history = remember { mutableStateListOf<HistoryItem>() }

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                selectedChartType = selectedChartType,
                chartColor = chartColor,
                onNavigateChartType = { navController.navigate("chartType") },
                onNavigateSettings = { navController.navigate("settings") },
                onNavigateHistory = { navController.navigate("history") },
                onSaveToHistory = { historyItem ->
                    history.add(0, historyItem)
                }
            )
        }
        composable("chartType") {
            ChartTypeScreen(
                chartColor = chartColor,
                onSelectChart = { chartType ->
                    selectedChartType = chartType
                    navController.popBackStack()
                }
            )
        }
        composable("settings") {
            SettingsScreen(
                currentColor = chartColor,
                onColorChange = { newColor ->
                    chartColor = newColor
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("history") {
            HistoryScreen(
                history = history,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
