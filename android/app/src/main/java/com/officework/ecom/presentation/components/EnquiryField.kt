package com.officework.ecom.presentation.components

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import com.officework.ecom.presentation.viewmodel.FormState

@Composable
fun EnquiryField(
    state: FormState,
    label: String,
    value: String,
    type: KeyboardType,
    onChange: (String) -> Unit,
) {
    val error = state.errors[label]
    val optional = label == "Phone" || label == "Message"
    OutlinedTextField(
        value,
        onChange,
        Modifier.fillMaxWidth(),
        enabled = !state.sending,
        label = { Text(label + if (optional) " (optional)" else "") },
        isError = error != null,
        minLines = if (label == "Message") 3 else 1,
        singleLine = label != "Message",
        keyboardOptions = KeyboardOptions(keyboardType = type),
    )
    if (error != null) Text(error, color = AppColors.Error)
}
