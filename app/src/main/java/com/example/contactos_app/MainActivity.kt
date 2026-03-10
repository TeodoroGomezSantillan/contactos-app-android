package com.example.contactos_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.contactos_app.navigation.AppNavigation
import com.example.contactos_app.ui.theme.Contactos_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Contactos_appTheme {
                AppNavigation()
            }
        }
    }
}