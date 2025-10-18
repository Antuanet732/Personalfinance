package com.c_antuanet.personalfinance.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.c_antuanet.personalfinance.screens.BudgetCalculatorScreen
import com.c_antuanet.personalfinance.screens.ExpenseLogScreen
import com.c_antuanet.personalfinance.screens.MainMenuScreen
import com.c_antuanet.personalfinance.screens.TipCalculatorScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main_menu") {
        composable("main_menu") {
            MainMenuScreen(navController = navController)
        }
        composable("tip_calculator") {
            TipCalculatorScreen(navController = navController)
        }
        composable("budget_calculator") {
            BudgetCalculatorScreen(navController = navController)
        }
        composable("expense_log") {
            ExpenseLogScreen(navController = navController)
        }
    }
}