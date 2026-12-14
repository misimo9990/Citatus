package com.example.citatus.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RegisterViewModel : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _isFormValid = MutableStateFlow(false)
    val isFormValid: StateFlow<Boolean> = _isFormValid.asStateFlow()

    fun onNameChanged(newName: String) {
        _name.value = newName
        validateForm()
    }

    fun onEmailChanged(newEmail: String) {
        _email.value = newEmail
        validateForm()
    }

    fun onPasswordChanged(newPassword: String) {
        _password.value = newPassword
        validateForm()
    }

    private fun validateForm() {
        _isFormValid.value = _name.value.isNotBlank() &&
                _email.value.isNotBlank() &&
                Patterns.EMAIL_ADDRESS.matcher(_email.value).matches() &&
                _password.value.length >= 6
    }
}