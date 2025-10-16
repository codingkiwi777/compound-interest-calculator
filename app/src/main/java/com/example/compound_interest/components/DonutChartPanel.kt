package com.example.compound_interest.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aay.compose.donutChart.DonutChart
import com.aay.compose.donutChart.model.PieChartData

@Composable
fun DonutChartPanel(vklad: Int, uroky: Double, chartColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            val pieChartData = listOf(
                PieChartData(
                    partName = "Vklad",
                    data = vklad.toDouble(),
                    color = chartColor,
                ),
                PieChartData(
                    partName = "Úroky",
                    data = uroky,
                    color = chartColor.copy(alpha = 0.6f),
                )
            )

            Box(Modifier.fillMaxSize()) {
                DonutChart(
                    modifier = Modifier.fillMaxSize(),
                    pieChartData = pieChartData,
                    centerTitle = "Celkem",
                    centerTitleStyle = TextStyle(
                        color = Color.DarkGray,
                        fontSize = 16.sp
                    ),
                    outerCircularColor = Color.LightGray,
                    innerCircularColor = Color.White,
                    ratioLineColor = Color.LightGray,
                )
            }
        }
    }
}
