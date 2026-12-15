package com.officework.ecom.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import dagger.hilt.android.lifecycle.HiltViewModel
import com.officework.ecom.domain.model.*
import com.officework.ecom.domain.usecase.*
import javax.inject.Inject

@HiltViewModel
class CatalogueViewModel @Inject constructor(
    args: SavedStateHandle,
    home: GetHome,
    category: GetCategory,
    search: SearchProducts,
) : LoadViewModel<Catalogue>({
    val id = args.get<String>("category")
    val term = args.get<String>("query")
    when {
        id != null -> category(id)
        term != null -> search(term)
        else -> home()
    }
})
