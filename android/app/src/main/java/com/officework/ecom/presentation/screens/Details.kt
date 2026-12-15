package com.officework.ecom.presentation.screens

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import com.officework.ecom.domain.model.Product
import androidx.compose.ui.text.font.*
import com.officework.ecom.presentation.components.*

@Composable
fun Details(p: Product, back: () -> Unit, enquire: () -> Unit) {
    Page("Details", back) {
        Photo(p, Modifier.fillMaxWidth().height(270.dp))
        Text(p.category.uppercase(), letterSpacing = 2.sp, color = AppColors.Accent, fontSize = 12.sp)
        Text(p.title, fontFamily = FontFamily.Serif, fontSize = 28.sp, lineHeight = 34.sp)
        Text(
            p.priceLabel() + "    ·    ★ " + p.stars + "  (" + p.reviews + " reviews)",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
        )
        Text(p.description, lineHeight = 24.sp)
        Button(enquire, Modifier.fillMaxWidth().heightIn(min = 54.dp)) { Text("Enquire") }
    }
}
