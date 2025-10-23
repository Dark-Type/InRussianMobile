package com.example.inrussian.platformInterfaces

import com.example.inrussian.components.main.profile.AppTheme
import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.navigation.configurations.Configuration
import kotlinx.serialization.Serializable

@Serializable
data class Credentials(
    val email: String,
    val password: String
)

interface UserConfigurationStorage {
    fun save(configuration: Configuration)
    fun get(): Configuration?
    suspend fun getTokens(): Tokens?
    suspend fun setTokens(tokens: Tokens)
    fun saveToken(token: String)
    fun getToken(): String?
    fun deleteToken()
    fun saveRefreshToken(token: String)
    fun getRefreshToken(): String?
    fun deleteRefreshToken()
    fun setCredentials(credentials: Credentials)
    fun getCredentials(): Credentials?
    fun deleteCreds()
    fun saveNotificationsEnabled(enabled: Boolean)
    fun getNotificationsEnabled(): Boolean?
    fun saveTheme(theme: AppTheme)
    fun getTheme(): AppTheme?
    fun clearAll()
}