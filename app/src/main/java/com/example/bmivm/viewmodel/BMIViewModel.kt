package com.example.bmivm.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    val bmi: String
        get() {
            val height = heightInput.toDoubleOrNull()
            val weight = weightInput.toDoubleOrNull()

            return if (height != null && weight != null && height > 0) {
                val result = weight / (height * height)
                String.format("%.2f", result)
            } else {
                ""
            }
        }
}