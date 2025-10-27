package com.example.inrussian.domain.usecase

import com.example.inrussian.data.client.auth.AuthRepositoryImpl
import com.example.inrussian.domain.common.failure.NoConnectionFailure
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.domain.models.models.auth.Tokens
import kotlin.coroutines.cancellation.CancellationException

class RefreshTokenUseCase(
    private val authRepositoryImpl: AuthRepositoryImpl
) {
    suspend fun execute(): Tokens? {
        val currentTokens = authRepositoryImpl.getTokens() ?: return null

        return try {
            authRepositoryImpl.refreshToken(currentTokens.refreshToken)
        } catch (e: Throwable) {
            if (e is CancellationException) throw e
            if (e is NoConnectionFailure) throw e

            val credentials = authRepositoryImpl.getCredentials()
                ?: throw IllegalStateException("No saved credentials")

            val authResponse = authRepositoryImpl.login(
                LoginModel(email = credentials.email, password = credentials.password)
            )
            val newTokens = Tokens(
                accessToken = authResponse.accessToken,
                refreshToken = authResponse.refreshToken
            )

            runCatching { authRepositoryImpl.serTokens(newTokens) }

            newTokens
        }
    }
}