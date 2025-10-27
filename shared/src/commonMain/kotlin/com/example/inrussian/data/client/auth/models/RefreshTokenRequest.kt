package com.example.inrussian.data.client.auth.models

import kotlinx.serialization.*

@Serializable
data class RefreshTokenRequest(
    @SerialName(value = "refreshToken")
    val refreshToken: String
)
