package com.officework.ecom.presentation.components

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.*

@Composable
fun Heading(title: String, back: (() -> Unit)? = null) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (back != null) TextButton(onClick = back) { Text("< Back") }
        Text(
            title,
            fontSize = if (back == null) 44.sp else 26.sp,
            lineHeight = 48.sp,
            fontFamily = FontFamily.Serif,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
        )
        if (back == null) {
            Spacer(Modifier.weight(1f))
            Text(
                "✦ Hello",
                color = AppColors.Accent,
                letterSpacing = 2.sp,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}
