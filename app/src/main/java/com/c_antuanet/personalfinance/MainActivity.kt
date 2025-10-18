package com.c_antuanet.personalfinance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.c_antuanet.personalfinance.navigation.AppNavigation
// IMPORTANTE: Verifica que tu tema se llame "PersonalfinanceTheme" en el archivo Theme.kt
import com.c_antuanet.personalfinance.ui.theme.PersonalfinanceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Si este nombre de tema da error, cámbialo por el que aparece en tu archivo Theme.kt
            PersonalfinanceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}