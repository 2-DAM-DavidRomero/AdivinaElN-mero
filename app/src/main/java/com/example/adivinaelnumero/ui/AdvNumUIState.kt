package com.example.adivinaelnumero.ui

import androidx.lifecycle.ViewModel
import kotlin.random.Random

data class AdvNumUIState (
    val numeroOculto: Int = (1..50).random(),
    val numeroIntroducido: String = "",
    val resultado: Int? = null  // 1 = Arriba, 0 = Correcto, -1 = Abajo
//  var listaNumerosUsados: List<Int> = emptyList()
)