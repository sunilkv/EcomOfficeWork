package com.officework.ecom.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.officework.ecom.presentation.viewmodel.*

@Composable
fun <T> LoadContent(model: LoadViewModel<T>, content: @Composable (T) -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
        when (val result = state) {
            Load.Loading -> CircularProgressIndicator()
            Load.Failed -> Button(onClick = model::retry) { Text("Couldn’t load · Retry") }
            is Load.Ready -> content(result.value)
        }
    }
}
