package com.example.adivinaelnumero.ui

import androidx.lifecycle.ViewModel
import kotlin.random.Random

data class AdvNumUIState (
    val numeroOculto: Int = (0..50).random(),
    val listaNumerosUsados: List<Int> = emptyList()
)