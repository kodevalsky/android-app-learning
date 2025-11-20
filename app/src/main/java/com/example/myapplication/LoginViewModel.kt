package com.example.myapplication

import android.widget.Toast
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class LoginViewModel : ViewModel() {
    data class LoginState (
        val username: String = "",
        val password: String = "",
        val isUserLoggedIn: Boolean = false
    )

    val loginState = MutableStateFlow(value = LoginState())

    sealed class LoginAction {
        data class SetUsername(val username: String) : LoginAction()
        data class SetPassword(val password: String) : LoginAction()
        data class LoginAttempt(val currentContext: android.content.Context) : LoginAction()
    }

    fun checkIfCredentialsValid(context: android.content.Context) {
        val message = if (loginState.value.username == "admin" && loginState.value.password == "password123") {
            "Login Successful"
        } else {
            "Invalid Credentials"
        }
        loginState.value = loginState.value.copy(isUserLoggedIn = true)
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.SetUsername -> {
                loginState.value = loginState.value.copy(username = action.username)
            }

            is LoginAction.SetPassword -> {
                loginState.value = loginState.value.copy(password = action.password)
            }

            is LoginAction.LoginAttempt -> {
                checkIfCredentialsValid(context = action.currentContext)
            }
        }
    }

}