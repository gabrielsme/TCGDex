package com.example.tcgdex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tcgdex.ui.navigation.AppNavigation
import com.example.tcgdex.ui.theme.TCGDexTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TCGDexTheme {
                AppNavigation()
            }
        }
    }
}
