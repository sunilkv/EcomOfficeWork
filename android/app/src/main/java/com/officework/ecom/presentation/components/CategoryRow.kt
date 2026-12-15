package com.officework.ecom.presentation.components

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.*
import com.officework.ecom.domain.model.Category

@Composable
fun CategoryRow(categories: List<Category>, onCategory: (String) -> Unit) {
    Row(
        Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        categories.forEach { c ->
            FilledTonalButton(
                onClick = { onCategory(c.id) },
                colors =
                    ButtonDefaults.filledTonalButtonColors(
                        containerColor = AppColors.CategoryBackground,
                        contentColor = MaterialTheme.colorScheme.primary,
                    ),
            ) {
                Text(c.name)
            }
        }
    }
}
