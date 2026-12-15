package com.officework.ecom.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import androidx.lifecycle.SavedStateHandle
import dagger.hilt.android.lifecycle.HiltViewModel
import com.officework.ecom.domain.model.*
import com.officework.ecom.domain.usecase.*
import javax.inject.Inject

@HiltViewModel
class EnquiryViewModel @Inject constructor(
    args: SavedStateHandle,
    private val submit: SubmitEnquiry,
) : ViewModel() {
    private val id = checkNotNull(args.get<String>("id")).toInt()
    private val form = MutableStateFlow(FormState(Enquiry(id)))
    val state = form.asStateFlow()

    fun edit(value: Enquiry) {
        if (!form.value.sending) form.value = FormState(value)
    }

    fun send() {
        val current = form.value
        if (current.sending || current.done) return
        val errors = submit.errors(current.draft)
        if (errors.isNotEmpty()) {
            form.value = current.copy(errors = errors)
            return
        }
        form.value = current.copy(sending = true, failure = null)
        viewModelScope.launch {
            try {
                submit(current.draft)
                form.value = current.copy(done = true, failure = null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                form.value =
                    current.copy(
                        failure =
                            "Delivery unconfirmed. Check your details and connection before retrying."
                    )
            }
        }
    }
}
