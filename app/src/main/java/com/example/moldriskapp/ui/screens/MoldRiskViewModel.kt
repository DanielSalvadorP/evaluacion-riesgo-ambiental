package com.example.moldriskapp.ui.screens

import androidx.compose.runtime.*

class MoldRiskViewModel {

    // AMBIENTE
    var humidityLevel by mutableStateOf(0)
    var visibleMold by mutableStateOf(0)
    var moldOdor by mutableStateOf(0)
    var ventilation by mutableStateOf(0)

    // EXPOSICIÓN
    var dailyHours by mutableStateOf(0)
    var frequency by mutableStateOf(0)
    var elderlyPresent by mutableStateOf(false)

    // SÍNTOMAS
    var symptomsCount by mutableStateOf(0)

    fun calculateScore(): Int {
        val environmentScore =
            humidityLevel + visibleMold + moldOdor + ventilation

        val exposureScore =
            dailyHours + frequency + if (elderlyPresent) 2 else 0

        val symptomsScore =
            symptomsCount * 2

        val total =
            environmentScore * 0.4 +
                    exposureScore * 0.3 +
                    symptomsScore * 0.3

        return total.toInt().coerceIn(0, 100)
    }
}
