package com.example.inrussian.domain.usecase

import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.platformInterfaces.UserConfigurationStorage

class GetBearerTokensUseCase(
    private val userConfigurationStorage: UserConfigurationStorage
) {
    fun execute(): Tokens? {
        val accessToken = userConfigurationStorage.getToken()
        val refreshToken = userConfigurationStorage.getRefreshToken()
        return if (accessToken != null && refreshToken != null) Tokens(
            accessToken,
            refreshToken
        )
        else
            null
    }
}