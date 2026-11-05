package com.example.burgerbroasterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.burgerbroasterapp.presentation.navigation.AppNavigation
import com.example.burgerbroasterapp.ui.theme.BurgerBroasterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BurgerBroasterAppTheme {
                AppNavigation()
            }
        }
    }
}

