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
fun BudgetCalculatorScreen(navController: NavController) {
    var income by remember { mutableStateOf("") }
    var rent by remember { mutableStateOf("") }
    var services by remember { mutableStateOf("") }
    var transport by remember { mutableStateOf("") }

    var totalFixedExpenses by remember { mutableStateOf("") }
    var remainingMoney by remember { mutableStateOf("") }

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "PE"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Presupuesto Mensual", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = income,
            onValueChange = { income = it },
            label = { Text("Ingreso Mensual (S/.)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = rent,
            onValueChange = { rent = it },
            label = { Text("Gasto en Alquiler (S/.)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = services,
            onValueChange = { services = it },
            label = { Text("Gasto en Servicios (S/.)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = transport,
            onValueChange = { transport = it },
            label = { Text("Gasto en Transporte (S/.)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val incomeValue = income.toDoubleOrNull() ?: 0.0
            val rentValue = rent.toDoubleOrNull() ?: 0.0
            val servicesValue = services.toDoubleOrNull() ?: 0.0
            val transportValue = transport.toDoubleOrNull() ?: 0.0

            val totalExpenses = rentValue + servicesValue + transportValue
            val remaining = incomeValue - totalExpenses

            totalFixedExpenses = "Total Gastos Fijos: ${currencyFormat.format(totalExpenses)}"
            remainingMoney = "Dinero Restante: ${currencyFormat.format(remaining)}"

        }) {
            Text("Calcular Presupuesto")
        }

        if (totalFixedExpenses.isNotEmpty()) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(totalFixedExpenses, style = MaterialTheme.typography.bodyLarge)
            Text(remainingMoney, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al Menú")
        }
    }
}