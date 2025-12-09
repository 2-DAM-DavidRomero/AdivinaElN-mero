package com.example.adivinaelnumero.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AdvNumViewModel: ViewModel() {

    private val _uiState = mutableStateOf(AdvNumUIState())
    val uiState: State<AdvNumUIState> = _uiState

    init {
        reiniciar()
    }

    // Función para actualizar el input
    fun actualizarNumeroIntroducido(nuevo: String) {
        _uiState.value = _uiState.value.copy(numeroIntroducido = nuevo)
    }

    fun adivinar(num:Int): Int{
        var estado = 2

        if (num > uiState.value.numeroOculto){
            estado = -1
        }else if (num < uiState.value.numeroOculto){
            estado = 1
        }else if (num == uiState.value.numeroOculto)
            estado = 0

        _uiState.value = _uiState.value.copy(
            numeroIntroducido = num.toString(),
            resultado = estado
        )

        return estado
    }

    // Función para reiniciar TODO
    fun reiniciar() {
        _uiState.value = AdvNumUIState() // vuelve todo al estado inicial
    }
}