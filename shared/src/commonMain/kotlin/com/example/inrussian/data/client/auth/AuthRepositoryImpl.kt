package com.example.inrussian.data.client.auth

import com.example.inrussian.data.client.auth.models.RefreshTokenRequest
import com.example.inrussian.data.client.models.PasswordResetRequest
import com.example.inrussian.data.client.models.RecoveryCheckRequest
import com.example.inrussian.data.client.models.RecoveryEmailRequest
import com.example.inrussian.domain.models.models.auth.AuthResponseModel
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.domain.models.models.auth.RegisterModel
import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.domain.toTokens
import com.example.inrussian.platformInterfaces.Credentials
import com.example.inrussian.platformInterfaces.UserConfigurationStorage
import com.example.inrussian.repository.auth.AuthRepository
import com.example.inrussian.repository.toAuthResponseModel
import com.example.inrussian.repository.toLoginRequest
import com.example.inrussian.repository.toRegisterModel
import io.ktor.utils.io.InternalAPI

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val userConfigurationStorage: UserConfigurationStorage
) :
    AuthRepository {

    @OptIn(InternalAPI::class)
    override suspend fun login(login: LoginModel): AuthResponseModel =
        authApi.login(login.toLoginRequest())
            .toAuthResponseModel()

    override suspend fun register(registerModel: RegisterModel): AuthResponseModel =
        authApi.register(registerModel.toRegisterModel())
            .toAuthResponseModel()

    override suspend fun refreshToken(token: String): Tokens =
        authApi.refresh(RefreshTokenRequest(token)).toTokens()

    override suspend fun sendMail(email: String) {
        authApi.recoveryRequest(RecoveryEmailRequest(email))
    }

    override suspend fun saveRefreshToken(token: String) {
        userConfigurationStorage.saveRefreshToken(token)
    }

    override suspend fun sendCode(code: String, mail: String): Boolean =
        authApi.recoveryCheck(RecoveryCheckRequest(mail, code)).ok


    override suspend fun updatePassword(email: String, code: String, password: String) {
        authApi.recoveryReset(PasswordResetRequest(email, code, password))
    }

    override suspend fun setToken(token: String) {
        userConfigurationStorage.saveToken(token)
    }

    override suspend fun getTokens(): Tokens? {
        return userConfigurationStorage.getTokens()
    }

    override suspend fun serTokens(tokens: Tokens) {
        userConfigurationStorage.setTokens(tokens)
    }

    override suspend fun getCredentials(): Credentials? {
        return userConfigurationStorage.getCredentials()
    }

    override suspend fun setCredentials(credentials: Credentials) {
        userConfigurationStorage.setCredentials(credentials)
    }
}