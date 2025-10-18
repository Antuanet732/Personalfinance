package com.c_antuanet.personalfinance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.NumberFormat
import java.util.*

@Composable
fun TipCalculatorScreen(navController: NavController) {
    var totalAmount by remember { mutableStateOf("") }
    var tipPercentage by remember { mutableStateOf("15") }
    var tipResult by remember { mutableStateOf("") }
    var totalToPay by remember { mutableStateOf("") }

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "PE"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Calculadora de Propinas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = totalAmount,
            onValueChange = { totalAmount = it },
            label = { Text("Monto total de la cuenta (S/.)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = tipPercentage,
            onValueChange = { tipPercentage = it },
            label = { Text("Porcentaje de propina (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val amountValue = totalAmount.toDoubleOrNull()
            val percentageValue = tipPercentage.toDoubleOrNull()

            if (amountValue != null && percentageValue != null) {
                val tip = amountValue * (percentageValue / 100)
                val total = amountValue + tip

                tipResult = "Monto de Propina: ${currencyFormat.format(tip)}"
                totalToPay = "Total a Pagar: ${currencyFormat.format(total)}"
            } else {
                tipResult = "Por favor, ingrese valores válidos."
                totalToPay = ""
            }
        }) {
            Text("Calcular Propina")
        }

        if (tipResult.isNotEmpty()) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(tipResult, style = MaterialTheme.typography.bodyLarge)
            Text(totalToPay, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al Menú")
        }
    }
}