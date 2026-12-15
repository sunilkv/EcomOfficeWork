package com.officework.ecom.presentation.screens

import com.officework.ecom.presentation.theme.AppColors
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.input.KeyboardType
import com.officework.ecom.domain.model.*
import com.officework.ecom.presentation.viewmodel.FormState
import com.officework.ecom.presentation.components.*

@Composable
fun Form(
    p: Product,
    state: FormState,
    edit: (Enquiry) -> Unit,
    send: () -> Unit,
    back: () -> Unit,
    home: () -> Unit,
) {
    Page("Enquiry", back) {
        if (state.done) {
            Text("Thank you!", fontFamily = FontFamily.Serif, fontSize = 34.sp)
            Text("Your enquiry about " + p.title + " has been sent to our sales team.")
            Button(home) { Text("Continue shopping") }
        } else {
            Text(p.title, fontWeight = FontWeight.Bold)
            val f = state.draft
            EnquiryField(state, "Name", f.name, KeyboardType.Text) { edit(f.copy(name = it)) }
            EnquiryField(state, "Email", f.email, KeyboardType.Email) { edit(f.copy(email = it)) }
            EnquiryField(state, "Phone", f.phone, KeyboardType.Phone) { edit(f.copy(phone = it.take(30))) }
            EnquiryField(state, "Message", f.message, KeyboardType.Text) { edit(f.copy(message = it)) }
            state.failure?.let { Text(it, color = AppColors.Error) }
            Button(send, Modifier.fillMaxWidth().heightIn(min = 54.dp), enabled = !state.sending) {
                Text(if (state.sending) "Sending." else "Submit enquiry")
            }
        }
    }
}
