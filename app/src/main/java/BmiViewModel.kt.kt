package com.example.bmi

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    // Inputs
    var height by mutableStateOf("")   // cm
        private set

    var weight by mutableStateOf("")   // kg
        private set

    // Output
    var bmi by mutableStateOf<Double?>(null)
        private set

    fun onHeightChange(value: String) {
        height = value
        recalc()
    }

    fun onWeightChange(value: String) {
        weight = value
        recalc()
    }

    private fun recalc() {
        val heightCm = height.replace(',', '.').toDoubleOrNull()
        val weightKg = weight.replace(',', '.').toDoubleOrNull()

        bmi = if (heightCm != null && weightKg != null && heightCm > 0.0) {
            val heightMeters = heightCm / 100.0
            weightKg / (heightMeters * heightMeters)
        } else {
            null
        }
    }
}
