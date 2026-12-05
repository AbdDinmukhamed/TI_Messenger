package com.example.ti_messenger.data

import android.content.Context
import android.net.Uri
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("settings")

class UserPreferencesRepository(context: Context){
    private val appContext = context.applicationContext
    private val dataStore = context.dataStore

    private val darkThemeKey = booleanPreferencesKey("dark_theme")
    private val themeNumberKey = intPreferencesKey(name="theme_number")

    private val userNameKey = stringPreferencesKey(name="username")
    private val phoneNumberKey = stringPreferencesKey(name="phone_number")
    private val bioKey = stringPreferencesKey(name="bio")
    private val profilePicKey = stringPreferencesKey("profile_pic")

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


    val userName = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
        .map{it[userNameKey] ?: ""}

    val phoneNumber = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
        .map{it[phoneNumberKey] ?: ""}

    val bio = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
        .map{it[bioKey] ?: ""}

    val profilePic = dataStore.data.catch{
        if (it is IOException){emit(emptyPreferences())}
        else{throw it}
    }
        .map{it[profilePicKey]}

    suspend fun setDarkTheme(enabled: Boolean){
        dataStore.edit{it[darkThemeKey] = enabled}
    }
    suspend fun setThemeNumber(id: Int){
        dataStore.edit{it[themeNumberKey] = id}
    }


    suspend fun setUserName(value: String){
        dataStore.edit{it[userNameKey] = value}
    }
    suspend fun setPhoneNumber(value: String){
        dataStore.edit{it[phoneNumberKey] = value}
    }
    suspend fun setBio(value: String){
        dataStore.edit{it[bioKey] = value}
    }

    suspend fun saveProfilePic(uri: Uri) = withContext(Dispatchers.IO) {
        appContext.filesDir.listFiles { f -> f.name.startsWith("pfp_") }?.forEach { it.delete() }
        val file = File(appContext.filesDir, "pfp_${System.currentTimeMillis()}.jpg")
        appContext.contentResolver.openInputStream(uri)?.use { i ->
            file.outputStream().use { i.copyTo(it) }
        }
        dataStore.edit { it[profilePicKey] = file.absolutePath }
    }
}