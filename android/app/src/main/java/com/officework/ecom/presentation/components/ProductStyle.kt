package com.officework.ecom.presentation.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import com.officework.ecom.domain.model.Product
import java.util.Locale

internal val shape = RoundedCornerShape(20.dp)

internal fun Product.priceLabel() = String.format(Locale.US, "$%.2f", price)
