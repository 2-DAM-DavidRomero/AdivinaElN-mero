package com.example.adivinaelnumero.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AdvNumViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(AdvNumUIState())
    val uiState: StateFlow<AdvNumUIState> = _uiState


    fun adivinar(num:Int): Int{
        var estado = 0

        if (num > uiState.value.numeroOculto){
            estado = -1
        }else if (num < uiState.value.numeroOculto){
            estado = 1
        }else
            estado = 0

        return estado
    }
}