package com.example.compound_interest.utils

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

fun formatNumber(number: Int): String {
    val symbols = DecimalFormatSymbols(Locale.US).apply {
        groupingSeparator = ','
    }
    val formatter = DecimalFormat("#,###", symbols)
    return formatter.format(number)
}

fun formatNumber(number: Double): String {
    val symbols = DecimalFormatSymbols(Locale.US).apply {
        groupingSeparator = ','
    }
    val formatter = DecimalFormat("#,###", symbols)
    return formatter.format(number.toInt())
}
