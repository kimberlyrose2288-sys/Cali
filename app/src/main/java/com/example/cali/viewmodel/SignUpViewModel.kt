package com.example.cali.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cali.data.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun onNameChange(value: String) {
        _name.value = value
    }

    fun onEmailChange(value: String) {
        _email.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun signUp(onSuccess: () -> Unit) {
        viewModelScope.launch {
            if (_name.value.isBlank()) {
                _message.value = "Please enter your name"
                return@launch
            }
            
            val result = AuthRepository.signup(
                _name.value,
                _email.value,
                _password.value
            )

            if (result.isSuccess) {
                _message.value = "Account created!"
                onSuccess()
            } else {
                _message.value = result.exceptionOrNull()?.message ?: "Sign up failed"
            }
        }
    }
}
