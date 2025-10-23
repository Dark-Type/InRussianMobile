package com.example.inrussian.repository.auth

import com.example.inrussian.domain.models.models.auth.AuthResponseModel
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.domain.models.models.auth.RegisterModel
import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.platformInterfaces.Credentials


interface AuthRepository {
    suspend fun login(login: LoginModel): AuthResponseModel
    suspend fun register(registerModel: RegisterModel): AuthResponseModel
    suspend fun refreshToken(token: String): Tokens
    suspend fun sendMail(email: String)
    suspend fun saveRefreshToken(token: String)
    suspend fun sendCode(code: String, mail: String): Boolean
    suspend fun updatePassword(email: String, code: String, password: String)
    suspend fun setToken(token: String)
    suspend fun getTokens(): Tokens?
    suspend fun serTokens(tokens:Tokens)
    suspend fun getCredentials(): Credentials?
    suspend fun setCredentials(credentials: Credentials)
}
