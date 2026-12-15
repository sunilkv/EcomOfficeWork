package com.officework.ecom.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

open class LoadViewModel<T>(private val fetch: suspend () -> T) : ViewModel() {
    private val result = MutableStateFlow<Load<T>>(Load.Loading)
    val state = result.asStateFlow()

    init {
        retry()
    }

    fun retry() {
        result.value = Load.Loading
        viewModelScope.launch {
            try {
                result.value = Load.Ready(fetch())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                result.value = Load.Failed
            }
        }
    }
}
