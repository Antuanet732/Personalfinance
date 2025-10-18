package com.c_antuanet.personalfinance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun MainMenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Gestor de Finanzas", fontSize = 24.sp, modifier = Modifier.padding(bottom = 24.dp))
        Button(onClick = { navController.navigate("tip_calculator") }, modifier = Modifier.fillMaxWidth()) {
            Text("Calculadora de Propinas")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("budget_calculator") }, modifier = Modifier.fillMaxWidth()) {
            Text("Calculadora de Presupuesto")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("expense_log") }, modifier = Modifier.fillMaxWidth()) {
            Text("Registro de Gastos Recientes")
        }
    }
}