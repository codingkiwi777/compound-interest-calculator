package com.example.compound_interest.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compound_interest.utils.formatNumber

@Composable
fun ControlPanel(
    pocatecniVklad: Int,
    onPocatecniVkladChange: (Int) -> Unit,
    mesicniVklad: Int,
    onMesicniVkladChange: (Int) -> Unit,
    urok: Int,
    onUrokChange: (Int) -> Unit,
    obdobi: Int,
    onObdobiChange: (Int) -> Unit,
    sliderColor: Color,
    onSliderReleased: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp)
        ) {
            Text(
                text = "Počáteční vklad: ${formatNumber(pocatecniVklad)}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Slider(
                value = pocatecniVklad.toFloat(),
                onValueChange = { onPocatecniVkladChange(it.toInt()) },
                onValueChangeFinished = onSliderReleased,
                valueRange = 0f..1000000f,
                colors = SliderDefaults.colors(
                    thumbColor = sliderColor,
                    activeTrackColor = sliderColor
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Měsíční vklad: ${formatNumber(mesicniVklad)}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Slider(
                value = mesicniVklad.toFloat(),
                onValueChange = { onMesicniVkladChange(it.toInt()) },
                onValueChangeFinished = onSliderReleased,
                valueRange = 0f..10000f,
                colors = SliderDefaults.colors(
                    thumbColor = sliderColor,
                    activeTrackColor = sliderColor
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Úrok: $urok",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Slider(
                value = urok.toFloat(),
                onValueChange = { onUrokChange(it.toInt()) },
                onValueChangeFinished = onSliderReleased,
                valueRange = 0f..10f,
                colors = SliderDefaults.colors(
                    thumbColor = sliderColor,
                    activeTrackColor = sliderColor
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Období: $obdobi",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Slider(
                value = obdobi.toFloat(),
                onValueChange = { onObdobiChange(it.toInt()) },
                onValueChangeFinished = onSliderReleased,
                valueRange = 0f..30f,
                colors = SliderDefaults.colors(
                    thumbColor = sliderColor,
                    activeTrackColor = sliderColor
                )
            )
        }
    }
}
