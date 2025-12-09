package com.example.adivinaelnumero.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adivinaelnumero.ui.theme.AdivinaElNumeroTheme
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AdvNumScren(
    advNumViewModel: AdvNumViewModel = viewModel()
) {
    Column(
        modifier = Modifier.fillMaxSize().systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        IntroducirNum(advNumViewModel)

    }

}

@Composable
fun IntroducirNum(advNumViewModel: AdvNumViewModel){
    val uiState by advNumViewModel.uiState

    Column(
        modifier = Modifier.fillMaxWidth().systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ingresa un número..."

        )

        OutlinedTextField(

            value = uiState.numeroIntroducido,
            onValueChange = { new ->
                // permitir sólo dígitos y limitar longitud razonable (2 dígitos, porque 50 tiene 2)
                val filtered = new.filter { it.isDigit() }
                // evitar leading zeros innecesarios: permitimos "0" pero lo validamos después
                val limited = if (filtered.isEmpty()) "" else {
                    // si parsea y > 50, lo ajustamos a "50"
                    val n = filtered.toIntOrNull() ?: 0
                    if (n > 50) "50" else filtered
                }
                advNumViewModel.actualizarNumeroIntroducido(limited)

            },
            label = { Text("Número (1..50)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.width(150.dp)
        )

        Button(
            modifier = Modifier.width(150.dp),
            onClick = {
                uiState.numeroIntroducido.toIntOrNull()?.let { numero ->
                    advNumViewModel.adivinar(numero)
                }
            }
        ) {
            Text("ADIVINA")
        }

        EstadoDelAdivinado(advNumViewModel,uiState.resultado)
    }

}
@Composable
fun EstadoDelAdivinado(advNumViewModel: AdvNumViewModel, num: Int?){
    when (num){
        1 -> MostarEstado("Arriba",Icons.Filled.KeyboardArrowUp,false,advNumViewModel)
        0 -> MostarEstado("¡Felicidades!",null,true,advNumViewModel)
        -1 -> MostarEstado("Abajo",Icons.Filled.KeyboardArrowDown,false,advNumViewModel)
    }
}

@Composable
fun MostarEstado(texto: String, imgVector: ImageVector?, mostrarBotonReinicio: Boolean,viewModel: AdvNumViewModel){
    Column {
        Row {
            if (imgVector != null) {
                Icon(
                    imageVector = imgVector,
                    contentDescription = "Info Estado"
                )
            }
            Text(
                fontSize = 24.sp,
                text = texto
            )
            if (imgVector != null) {
                Icon(
                    imageVector = imgVector,
                    contentDescription = "Info Estado"
                )
            }
        }
        if (mostrarBotonReinicio){
            Button(
                modifier = Modifier.width(150.dp),
                onClick = {
                    viewModel.reiniciar()
                }
            ) {
                Text("REINICIAR")
            }
        }
    }
}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun GreetingPreview() {
    AdivinaElNumeroTheme {
        AdvNumScren()
    }
}