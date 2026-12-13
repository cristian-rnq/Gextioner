package com.example.applicationgestioninventario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.applicationgestioninventario.presentation.navigation.NavGraph
import com.example.applicationgestioninventario.ui.theme.ApplicationGestionInventarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApplicationGestionInventarioTheme {
                NavGraph()
            }
        }
    }
}
