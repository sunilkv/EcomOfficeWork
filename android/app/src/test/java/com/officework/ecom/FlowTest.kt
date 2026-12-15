package com.officework.ecom

import androidx.lifecycle.SavedStateHandle
import com.officework.ecom.domain.model.Enquiry
import com.officework.ecom.domain.usecase.SubmitEnquiry
import com.officework.ecom.presentation.viewmodel.*
import kotlinx.coroutines.*
import kotlinx.coroutines.test.*
import org.junit.*
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class FlowTest {
    private val dispatcher = StandardTestDispatcher()
    private val valid = Enquiry(12, "Sam Demo", "sam@example.com")

    @Before fun setup() = Dispatchers.setMain(dispatcher)

    @After fun cleanup() = Dispatchers.resetMain()

    @Test
    fun invalidFieldsBlockSend() {
        val vm = EnquiryViewModel(SavedStateHandle(mapOf("id" to "12")), SubmitEnquiry { fail() })
        vm.edit(valid.copy(email = "x", phone = "1"))
        vm.send()
        assertEquals(setOf("Email", "Phone"), vm.state.value.errors.keys)
    }

    @Test
    fun submitOnlyOnce() {
        var calls = 0
        val vm = EnquiryViewModel(SavedStateHandle(mapOf("id" to "12")), SubmitEnquiry { calls++ })
        vm.edit(valid)
        vm.send()
        vm.send()
        assertTrue(vm.state.value.sending)
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(1, calls)
        assertTrue(vm.state.value.done)
    }

    @Test
    fun failedSubmissionKeepsDraft() {
        val vm = EnquiryViewModel(SavedStateHandle(mapOf("id" to "12")), SubmitEnquiry { error("SMTP") })
        vm.edit(valid)
        vm.send()
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(valid, vm.state.value.draft)
        assertNotNull(vm.state.value.failure)
        assertFalse(vm.state.value.done)
    }

    @Test
    fun retryAfterOffline() {
        var attempts = 0
        val vm = LoadViewModel { if (++attempts == 1) error("offline") else "ready" }
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(Load.Failed, vm.state.value)
        vm.retry()
        dispatcher.scheduler.advanceUntilIdle()
        assertEquals(Load.Ready("ready"), vm.state.value)
    }
}
