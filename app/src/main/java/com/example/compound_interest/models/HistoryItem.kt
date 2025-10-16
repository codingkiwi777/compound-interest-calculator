package com.example.compound_interest.models

data class HistoryItem(
    val pocatecniVklad: Int,
    val mesicniVklad: Int,
    val urok: Int,
    val obdobi: Int,
    val nasporenaSuma: Double,
    val uroky: Double
)
