package com.example.compound_interest.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.compound_interest.components.BarChartPanel
import com.example.compound_interest.components.DonutChartPanel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartTypeScreen(chartColor: Color, onSelectChart: (String) -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray,
        topBar = {
            TopAppBar(
                title = { Text("Výběr typu grafu") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.LightGray
                )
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
            Column(
                modifier = Modifier.clickable { onSelectChart("bar") }
            ) {
                BarChartPanel(vklad = 50000, uroky = 30526.0, barColor = chartColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier.clickable { onSelectChart("donut") }
            ) {
                DonutChartPanel(vklad = 50000, uroky = 30526.0, chartColor = chartColor)
            }
        }
    }
}
