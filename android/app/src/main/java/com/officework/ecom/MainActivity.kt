package com.officework.ecom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.officework.ecom.presentation.theme.AppColors
import dagger.hilt.android.AndroidEntryPoint
import com.officework.ecom.presentation.Routes

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = true
        setContent {
            MaterialTheme(colorScheme = AppColors.LightScheme) {
                Surface(Modifier.fillMaxSize()) { Routes() }
            }
        }
    }
}
