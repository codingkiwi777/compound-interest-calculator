package com.example.compound_interest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.example.compound_interest.navigation.MyApp
import com.example.compound_interest.ui.theme.Compound_interestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = Color.LightGray.toArgb(),
                darkScrim = Color.LightGray.toArgb()
            )
        )

        setContent {
            Compound_interestTheme {
                MyApp()
            }
        }
    }
}
