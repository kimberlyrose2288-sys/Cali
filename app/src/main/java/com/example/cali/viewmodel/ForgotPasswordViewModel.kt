package com.example.cali.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ForgotPasswordViewModel : ViewModel() {

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun onEmailChange(value: String) {
        _email.value = value
    }

    fun sendReset() {
        _message.value = if (_email.value.isNotEmpty()) {
            "Reset link sent!"
        } else {
            "Enter your email"
        }
    }
}