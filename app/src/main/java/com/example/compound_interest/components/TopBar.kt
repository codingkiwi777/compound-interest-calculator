package com.example.compound_interest.components

import androidx.compose.material.DropdownMenu
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    menuExpanded: Boolean,
    onMenuExpandedChange: (Boolean) -> Unit,
    onNavigateChartType: () -> Unit,
    onNavigateSettings: () -> Unit,
    onNavigateHistory: () -> Unit
) {
    TopAppBar(
        title = { Text("Spořicí kalkulačka") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.LightGray
        ),
        actions = {
            IconButton(onClick = { onMenuExpandedChange(!menuExpanded) }) {
                Icon(
                    Icons.Default.MoreVert,
                    "Menu"
                )
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { onMenuExpandedChange(false) }
            ) {
                DropdownMenuItem(
                    text = { Text("Chart-Type") },
                    onClick = {
                        onMenuExpandedChange(false)
                        onNavigateChartType()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Settings") },
                    onClick = {
                        onMenuExpandedChange(false)
                        onNavigateSettings()
                    }
                )
                DropdownMenuItem(
                    text = { Text("History") },
                    onClick = {
                        onMenuExpandedChange(false)
                        onNavigateHistory()
                    }
                )
            }
        }
    )
}
