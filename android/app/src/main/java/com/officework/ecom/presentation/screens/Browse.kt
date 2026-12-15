package com.officework.ecom.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.ui.text.font.*
import com.officework.ecom.domain.model.Catalogue
import com.officework.ecom.presentation.components.*

@Composable
fun Browse(
    data: Catalogue,
    open: (Int) -> Unit,
    search: (String) -> Unit,
    back: (() -> Unit)? = null,
    title: String = "OfficeWorks",
    initial: String = "",
    onCategory: (String) -> Unit = {},
) {
    var term by rememberSaveable(initial) { mutableStateOf(initial) }

    LazyVerticalGrid(
        GridCells.Adaptive(144.dp),
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Heading(title, back)
                ProductSearch(term, onTermChange = { term = it }) { query ->
                    term = ""
                    search(query)
                }
                if (data.categories.isNotEmpty()) {
                    CategoryRow(data.categories) { id ->
                        term = ""
                        onCategory(id)
                    }
                }
            }
        }
        data.shelves.forEach { shelf ->
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    shelf.title,
                    fontFamily = FontFamily.Serif,
                    fontSize = 25.sp,
                    lineHeight = 30.sp,
                )
            }
            if (shelf.products.isEmpty())
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Text("No products found. Try another search.")
                }
            items(shelf.products, key = { it.id }) { p ->
                ProductCard(p) { id ->
                    term = ""
                    open(id)
                }
            }
        }
    }
}
