package com.example.inrussian.platformInterfaces
import android.content.Context
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.inrussian.components.main.profile.AppTheme
import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.navigation.configurations.Configuration
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class UserConfigurationStorageImpl(private val context: Context) : UserConfigurationStorage {
    private val Context.dataStore by preferencesDataStore(name = "config_storage")

    private val key = stringPreferencesKey("last_configuration")
    private val tokenKey = stringPreferencesKey("user_token")
    private val refreshTokenKey = stringPreferencesKey("refresh_token")

    private val notificationsKey = stringPreferencesKey("notifications_enabled")
    private val themeKey = stringPreferencesKey("app_theme")

    // --------------------------
    // App configuration (DataStore)
    // --------------------------



    override fun save(configuration: Configuration) {
        runBlocking {
            context.dataStore.edit { prefs: MutablePreferences ->
                prefs[key] = when (configuration) {
                    Configuration.Auth -> "Auth"
                    Configuration.Onboarding -> "Onboarding"
                    Configuration.Main -> "Main"
                }
            }
        }
    }

    override fun get(): Configuration? {
        return runBlocking {
            val prefs = context.dataStore.data.first()
            when (prefs[key]) {
                "Auth" -> Configuration.Auth
                "Onboarding" -> Configuration.Onboarding
                "Main" -> Configuration.Main
                else -> null
            }
        }
    }

    override suspend fun getTokens(): Tokens? {
        TODO("Not yet implemented")
    }

    override suspend fun setTokens(tokens: Tokens) {
        TODO("Not yet implemented")
    }

    // --------------------------
    // Tokens (DataStore)
    // --------------------------
    override fun saveToken(token: String) {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[tokenKey] = token
            }
        }
    }

    override fun getToken(): String? {
        return runBlocking {
            val prefs = context.dataStore.data.first()
            prefs[tokenKey]
        }
    }

    override fun deleteToken() {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs.remove(tokenKey)
            }
        }
    }

    override fun saveRefreshToken(token: String) {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[refreshTokenKey] = token
            }
        }
    }

    override fun getRefreshToken(): String? {
        return runBlocking {
            val prefs = context.dataStore.data.first()
            prefs[refreshTokenKey]
        }
    }

    override fun deleteRefreshToken() {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs.remove(refreshTokenKey)
            }
        }
    }

    // --------------------------
    // Credentials (EncryptedSharedPreferences)
    // --------------------------
    private fun getEncryptedPrefs(context: Context) =
        EncryptedSharedPreferences.create(
            context,
            "secure_prefs",
            MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build(),
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

    override fun setCredentials(credentials: Credentials) {
        val prefs = getEncryptedPrefs(context)
        prefs.edit()
            .putString("email", credentials.email)
            .putString("password", credentials.password)
            .apply()
    }

    override fun getCredentials(): Credentials? {
        val prefs = getEncryptedPrefs(context)
        val email = prefs.getString("email", null)
        val password = prefs.getString("password", null)
        return if (email != null && password != null) Credentials(email, password) else null
    }

    override fun deleteCreds() {
        val prefs = getEncryptedPrefs(context)
        prefs.edit().remove("user_email").remove("user_password").apply()
    }
    override fun saveNotificationsEnabled(enabled: Boolean){
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[notificationsKey] = enabled.toString()
            }
        }
    }
    override fun getNotificationsEnabled(): Boolean? {
        return runBlocking {
            val prefs = context.dataStore.data.first()
            prefs[notificationsKey]?.toBoolean()
        }
    }
    override fun saveTheme(theme: AppTheme){
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[themeKey] = when(theme){
                    AppTheme.SYSTEM -> "SYSTEM"
                    AppTheme.LIGHT -> "LIGHT"
                    AppTheme.DARK -> "DARK"
                }
            }
        }
    }
    override fun getTheme(): AppTheme?{
        return runBlocking {
            val prefs = context.dataStore.data.first()
            when(prefs[themeKey]){
                "SYSTEM" -> AppTheme.SYSTEM
                "LIGHT" -> AppTheme.LIGHT
                "DARK" -> AppTheme.DARK
                else -> null
            }
        }
    }

    override fun clearAll() {
        runBlocking {
            context.dataStore.edit { prefs ->
                prefs.clear()
            }
        }
        val prefs = getEncryptedPrefs(context)
        prefs.edit().clear().apply()
    }
}