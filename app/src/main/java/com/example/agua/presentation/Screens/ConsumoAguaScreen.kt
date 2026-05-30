package com.example.agua.presentation.Screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


import androidx.lifecycle.viewmodel.compose.viewModel


//dropdown
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.agua.presentation.Screens.calculos.CalculoAgua

@Composable
fun ConsumoAguaScreen(navController: NavController,viewModel: CalculoAgua = viewModel()){
    val context = LocalContext.current
    
    //variables del formulario
    
    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }

    //Para el Dropdown de Género
    var genero by remember { mutableStateOf("Sin especificar") }
    var expanded by remember { mutableStateOf(false) }
    var factor by remember { mutableStateOf(1.00) } // Aquí se guarda el 1.02, 1.01 o 1.00

    LaunchedEffect(viewModel.mensajeError) {
        viewModel.mensajeError?.let { errorText ->
            Toast.makeText(context , errorText, Toast.LENGTH_SHORT).show()
            viewModel.errorMostrado()
        }
    }


    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
            .statusBarsPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("CONSUMO DIARIO DE AGUA",
            style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = nombre,
            onValueChange = {nombre = it},
            label = { Text("Nombre")},
            placeholder = { Text("Nombre")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = {peso = it},
            label = { Text("Peso")},
            placeholder = { Text("Peso")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))


        //DROPDOWN
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = genero,
                onValueChange = {},
                readOnly = true, // Bloquea el teclado
                label = { Text("Género") },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = true }, // ✔️ AHORA TODO EL CUADRO ABRE EL MENÚ
                trailingIcon = {
                    IconButton(onClick = { expanded = true }) { Text("▼") }
                }
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Masculino (1.02)") },
                    onClick = { genero = "Masculino"; factor = 1.02; expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Femenino (1.01)") },
                    onClick = { genero = "Femenino"; factor = 1.01; expanded = false }
                )
                DropdownMenuItem(
                    text = { Text("Sin especificar (1.00)") },
                    onClick = { genero = "Sin especificar"; factor = 1.00; expanded = false }
                )
            }

        }
        Button(
            onClick = {
                // Pasamos la variable 'peso' (String) y 'factor' (Double) al ViewModel
                viewModel.calcularLitros(pesoInput = peso, factorGenero = factor, name = nombre)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("CALCULAR")
        }
        if (viewModel.resultadoTexto.isNotBlank()) {
            Spacer(modifier = Modifier.height(24.dp))

            // 1. Muestra el nombre y los litros calculados
            Text(
                text = viewModel.resultadoTexto,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 2. NUEVO: Botón para regresar al menú (usa OutlinedButton para que se vea secundario)
            OutlinedButton(
                onClick = {
                    // popBackStack() destruye esta pantalla y te regresa automáticamente a la anterior
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("REGRESAR AL MENÚ")
            }
    }
}
}