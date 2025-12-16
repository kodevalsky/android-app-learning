package com.example.myapplication

import android.app.Application
import android.content.Context
import androidx.core.content.edit

class UserStore(private val application: Application) {
    private val sharedPreferences = application.getSharedPreferences("login_prefs", Context.MODE_PRIVATE)

    private val usernameKey = "username"
    private val loggedInKey = "logged_in"


    fun writeUserName(username: String ){
        sharedPreferences.edit{{
        sharedPreferences.edit{
            putString(usernameKey, username)
        }
    }
            putString(usernameKey, username)
        }
    }

    fun writeLoginState(state: Boolean){
        sharedPreferences.edit{
            putBoolean(loggedInKey, state)
        }
    }

    fun readUserName() : String {
        val username = sharedPreferences.getString(usernameKey, "")
        return if (username != null) {
            username
        } else {
            ""
        }
    }

    fun readLoginState(): Boolean {
        return sharedPreferences.getBoolean(loggedInKey, false)
    }
}