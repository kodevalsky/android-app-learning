package com.example.myapplication

import android.app.Application
import android.widget.Toast
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class LoginViewModel(private val application: Application) : AndroidViewModel(application) {
    data class LoginState (
        val username: String = "",
        val password: String = "",
        val isUserLoggedIn: Boolean = false
    )

    private val _loginState = MutableStateFlow(value = LoginState())

    val loginState = _loginState.asStateFlow()

    init {
        val prefs = runBlocking { application.dataStore.data.first() }
        val userName = prefs[usernameKey] ?: ""
        val isLoggedIn = prefs[isLoggedInKey] ?: false

        _loginState.value = _loginState.value.copy(
            username = userName,
            isUserLoggedIn = isLoggedIn
        )

    }
    sealed class LoginAction {
        data class SetUsername(val username: String) : LoginAction()
        data class SetPassword(val password: String) : LoginAction()
        data class LoginAttempt(val currentContext: android.content.Context) : LoginAction()
    }

    fun checkIfCredentialsValid(context: android.content.Context) {
        val message = if (_loginState.value.username == "admin" && _loginState.value.password == "password123") {
            viewModelScope.launch {
                application.dataStore.edit { preferences ->
                    preferences[isLoggedInKey] = true
                    preferences[usernameKey] = _loginState.value.username
                }
            _loginState.value = _loginState.value.copy(isUserLoggedIn = true)
            }
            "Login Successful"
        } else {
            "Invalid Credentials"
        }
        _loginState.value = _loginState.value.copy(isUserLoggedIn = true)
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.SetUsername -> {
                _loginState.value = _loginState.value.copy(username = action.username)
            }

            is LoginAction.SetPassword -> {
                _loginState.value = _loginState.value.copy(password = action.password)
            }

            is LoginAction.LoginAttempt -> {
                checkIfCredentialsValid(context = action.currentContext)
            }
        }
    }

}