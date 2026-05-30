package com.example.agua.presentation.Screens.calculos

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculoAgua : ViewModel() {
    var resultadoTexto by mutableStateOf("")
        private set // Solo el ViewModel puede modificar este texto directamente

    //  NUEVO: Estado exclusivo para capturar mensajes de error de validación
    var mensajeError by mutableStateOf<String?>(null)
        private set

    fun calcularLitros(pesoInput: String, factorGenero: Double, name: String) {

        // Al iniciar un nuevo cálculo, limpiamos los estados anteriores
        resultadoTexto = ""
        mensajeError = null


        //  VALIDACIÓN: Todos los campos son obligatorios
        if (name.isBlank() || pesoInput.isBlank()) {
            mensajeError = "Todos los campos son obligatorios"
            return
        }

        //  VALIDACIÓN: Intentar convertir a número
        val pesoNumero = pesoInput.toDoubleOrNull()
        if (pesoNumero == null) {
            mensajeError = "El peso debe ser un número válido"
            return
        }

        // 3. VALIDACIÓN: El peso debe ser un número positivo entre 5 y 200
        if (pesoNumero < 5 || pesoNumero > 200) {
            mensajeError = "El peso debe estar entre 5 y 200 kg"
            return
        }

        // Aplicación de la fórmula matemática exacta
        val litrosRecomendados = pesoNumero * 0.035 * factorGenero

        // Formateamos el número para que solo muestre dos decimales
        val litrosFormateados = "%.2f".format(litrosRecomendados)
        resultadoTexto = "$name debe beber aprox: $litrosFormateados L"
    }

    // Función auxiliar para limpiar el error una vez mostrado
    fun errorMostrado() {
        mensajeError = null
    }
}