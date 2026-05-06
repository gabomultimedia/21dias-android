package com.veintiundias.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.veintiundias.app.domain.models.User
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "app_prefs")

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val json = Json { ignoreUnknownKeys = true }

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
        private val USER_KEY = stringPreferencesKey("user_data")
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token
        }
    }

    suspend fun saveUser(user: User) {
        val userJson = json.encodeToString(UserData(user.id, user.name, user.email, user.isPremium, user.createdAt))
        context.dataStore.edit { prefs ->
            prefs[USER_KEY] = userJson
        }
    }

    suspend fun clearAuth() {
        context.dataStore.edit { prefs ->
            prefs.remove(TOKEN_KEY)
            prefs.remove(USER_KEY)
        }
    }

    val token: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[TOKEN_KEY]
    }

    val user: Flow<User?> = context.dataStore.data.map { prefs ->
        prefs[USER_KEY]?.let {
            try {
                val data = json.decodeFromString<UserData>(it)
                User(data.id, data.name, data.email, data.isPremium, data.createdAt)
            } catch (e: Exception) { null }
            }
        }

    fun getTokenSync(): String? = runBlocking {
        token.first()
    }

    suspend fun getUserSync(): User? = user.first()

    private data class UserData(
        val id: String,
        val name: String,
        val email: String,
        val isPremium: Boolean,
        val createdAt: String
    )
}