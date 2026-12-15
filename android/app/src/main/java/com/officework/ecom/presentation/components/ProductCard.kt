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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.*

@Composable
fun ProductCard(p: Product, open: (Int) -> Unit) {
    Column(Modifier.clip(shape).clickable { open(p.id) }.padding(bottom = 6.dp)) {
        Photo(p, Modifier.fillMaxWidth().aspectRatio(1f))
        Text(
            p.title,
            Modifier.padding(top = 10.dp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Medium,
        )
        Row(
            Modifier.fillMaxWidth().padding(top = 5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(p.priceLabel(), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("★ " + p.stars, color = AppColors.Accent, fontSize = 13.sp)
        }
    }
}
