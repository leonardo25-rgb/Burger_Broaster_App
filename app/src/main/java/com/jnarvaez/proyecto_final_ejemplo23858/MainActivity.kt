package com.jnarvaez.proyecto_final_ejemplo23858

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.AppScaffold
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.event.UiEventBus
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation.AppNavigation
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.Proyecto_final_ejemplo23858Theme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var eventBus: UiEventBus

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Proyecto_final_ejemplo23858Theme {
                val navHostController = rememberNavController()
                AppScaffold(navHostController, eventBus) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    ) {
                        AppNavigation(navHostController)
                    }
                }
            }
        }
    }
}