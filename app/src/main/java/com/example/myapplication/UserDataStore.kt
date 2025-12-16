package com.example.myapplication

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "UserStore")

val isLoggedInKey = booleanPreferencesKey("isLoggedIn")
val usernameKey = stringPreferencesKey("username")