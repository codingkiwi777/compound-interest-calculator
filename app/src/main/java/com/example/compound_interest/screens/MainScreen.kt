package com.example.compound_interest.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.compound_interest.components.BarChartPanel
import com.example.compound_interest.components.ControlPanel
import com.example.compound_interest.components.DonutChartPanel
import com.example.compound_interest.components.InfoPanel
import com.example.compound_interest.components.TopBar
import com.example.compound_interest.models.HistoryItem
import kotlin.math.pow

@Composable
fun MainScreen(
    selectedChartType: String,
    chartColor: Color,
    onNavigateChartType: () -> Unit,
    onNavigateSettings: () -> Unit,
    onNavigateHistory: () -> Unit,
    onSaveToHistory: (HistoryItem) -> Unit
) {
    var pocatecniVklad by remember { mutableIntStateOf(50000) }
    var mesicniVklad by remember { mutableIntStateOf(2000) }
    var urok by remember { mutableIntStateOf(5) }
    var obdobi by remember { mutableIntStateOf(20) }
    var menuExpanded by remember { mutableStateOf(false) }
    var isFirstRun by rememberSaveable { mutableStateOf(true) }
    val urokDesetinne = urok / 100.0
    val pocetMesicu = obdobi * 12.0

    // Vzorec pro složený úrok s pravidelnými vklady
    val budouciHodnotaPocatecnihoVkladu = pocatecniVklad * (1 + urokDesetinne / 12).pow(pocetMesicu)
    val budouciHodnotaMesicnichVkladu = if (urokDesetinne > 0) {
        mesicniVklad * (((1 + urokDesetinne / 12).pow(pocetMesicu) - 1) / (urokDesetinne / 12))
    } else {
        mesicniVklad * pocetMesicu
    }

    val nasporenaSuma = budouciHodnotaPocatecnihoVkladu + budouciHodnotaMesicnichVkladu
    val celkemVlozeno = pocatecniVklad + (mesicniVklad * pocetMesicu)
    val uroky = nasporenaSuma - celkemVlozeno

    // Uložení pouze první výchozí pozice
    LaunchedEffect(Unit) {
        if (isFirstRun) {
            val historyItem = HistoryItem(
                pocatecniVklad = pocatecniVklad,
                mesicniVklad = mesicniVklad,
                urok = urok,
                obdobi = obdobi,
                nasporenaSuma = nasporenaSuma,
                uroky = uroky
            )
            onSaveToHistory(historyItem)
            isFirstRun = false
        }
    }

    // Funkce pro uložení do historie
    val saveCurrentState = {
        val historyItem = HistoryItem(
            pocatecniVklad = pocatecniVklad,
            mesicniVklad = mesicniVklad,
            urok = urok,
            obdobi = obdobi,
            nasporenaSuma = nasporenaSuma,
            uroky = uroky
        )
        onSaveToHistory(historyItem)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray,
        topBar = {
            TopBar(
                menuExpanded = menuExpanded,
                onMenuExpandedChange = { menuExpanded = it },
                onNavigateChartType = onNavigateChartType,
                onNavigateSettings = onNavigateSettings,
                onNavigateHistory = onNavigateHistory
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            InfoPanel(nasporenaSuma = nasporenaSuma, uroky = uroky)
            Spacer(modifier = Modifier.height(16.dp))

            if (selectedChartType == "bar") {
                BarChartPanel(vklad = celkemVlozeno.toInt(), uroky = uroky, barColor = chartColor)
            } else {
                DonutChartPanel(vklad = celkemVlozeno.toInt(), uroky = uroky, chartColor = chartColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            ControlPanel(
                pocatecniVklad = pocatecniVklad,
                onPocatecniVkladChange = { pocatecniVklad = it },
                mesicniVklad = mesicniVklad,
                onMesicniVkladChange = { mesicniVklad = it },
                urok = urok,
                onUrokChange = { urok = it },
                obdobi = obdobi,
                onObdobiChange = { obdobi = it },
                sliderColor = chartColor,
                onSliderReleased = saveCurrentState
            )
        }
    }
}
