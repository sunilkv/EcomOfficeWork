package com.officework.ecom.presentation.components

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import com.officework.ecom.domain.model.Product
import androidx.compose.foundation.*
import androidx.compose.ui.draw.clip
import coil.compose.SubcomposeAsyncImage

@Composable
fun Photo(p: Product, modifier: Modifier) {
    SubcomposeAsyncImage(
        p.image,
        p.title,
        modifier.clip(shape).background(AppColors.PhotoBackground).padding(14.dp),
        error = { Box(contentAlignment = Alignment.Center) { Text("Image unavailable") } },
    )
}
