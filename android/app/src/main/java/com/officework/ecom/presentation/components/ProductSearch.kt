package com.officework.ecom.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.text.*
import androidx.compose.ui.text.input.*

@Composable
fun ProductSearch(term: String, onTermChange: (String) -> Unit, search: (String) -> Unit) {
    val submit: () -> Unit = { if (term.isNotBlank()) search(term.trim()) }
    OutlinedTextField(
        term,
        { onTermChange(it.take(200)) },
        Modifier.fillMaxWidth(),
        singleLine = true,
        shape = shape,
        placeholder = { Text("Search products") },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { submit() }),
        trailingIcon = {
            TextButton(onClick = submit, enabled = term.isNotBlank()) { Text("Search") }
        },
    )
}
