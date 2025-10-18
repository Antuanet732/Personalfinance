package com.c_antuanet.personalfinance.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import java.text.NumberFormat
import java.util.*

data class Expense(
    val description: String,
    val amount: Double,
    val category: String,
    val imageUrl: String
)

// Lista de gastos de ejemplo
val expenseList = listOf(
    Expense("Almuerzo de trabajo", 45.00, "Comida", "https://via.placeholder.com/150/FFC107/FFFFFF?text=Comida"),
    Expense("Entrada al cine", 30.00, "Ocio", "https://via.placeholder.com/150/E91E63/FFFFFF?text=Ocio"),
    Expense("Supermercado (semanal)", 120.50, "Compras", "https://via.placeholder.com/150/4CAF50/FFFFFF?text=Compras"),
    Expense("Recibo de Luz", 85.00, "Servicios", "https://via.placeholder.com/150/03A9F4/FFFFFF?text=Servicios"),
    Expense("Gasolina", 100.00, "Transporte", "https://via.placeholder.com/150/9E9E9E/FFFFFF?text=Auto")
)

@Composable
fun ExpenseLogScreen(navController: NavController) {
    val totalExpense = expenseList.sumOf { it.amount }
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("es", "PE"))

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp)
        ) {
            items(expenseList) { expense ->
                ExpenseCard(expense, currencyFormat)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
        Text(
            text = "Gasto Total Acumulado: ${currencyFormat.format(totalExpense)}",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Volver al Menú")
        }
    }
}

@Composable
fun ExpenseCard(expense: Expense, currencyFormat: NumberFormat) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = expense.imageUrl,
                contentDescription = expense.description,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(expense.description, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Categoría: ${expense.category}", style = MaterialTheme.typography.bodyMedium)
                Text(currencyFormat.format(expense.amount), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
