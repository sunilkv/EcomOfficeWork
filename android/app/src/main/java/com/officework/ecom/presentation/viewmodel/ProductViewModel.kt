package com.officework.ecom.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import dagger.hilt.android.lifecycle.HiltViewModel
import com.officework.ecom.domain.model.*
import com.officework.ecom.domain.usecase.*
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    args: SavedStateHandle,
    getProduct: GetProduct,
) : LoadViewModel<Product>({ getProduct(checkNotNull(args.get<String>("id")).toInt()) })
