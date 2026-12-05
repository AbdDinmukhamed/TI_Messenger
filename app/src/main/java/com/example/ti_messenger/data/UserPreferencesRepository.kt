package com.example.ti_messenger.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("settings")

class UserPreferencesRepository(context: Context){
    private val dataStore = context.dataStore
    private val darkThemeKey = booleanPreferencesKey("dark_theme")
    private val themeNumberKey = intPreferencesKey(name="theme_number")

    val themeNumber = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
    .map{it[themeNumberKey] ?: 0}

    val darkTheme = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
    .map{it[darkThemeKey] ?: false}

    suspend fun setDarkTheme(enabled: Boolean){
        dataStore.edit{it[darkThemeKey] = enabled}
    }
    suspend fun setThemeNumber(id: Int){
        dataStore.edit{it[themeNumberKey] = id}
    }
}