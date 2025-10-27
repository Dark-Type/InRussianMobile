package com.example.inrussian.data.client.auth.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.openapitools.client.models.UserInfo

@Serializable
data class LoginResponse(
    @SerialName(value = "success") val success: Boolean,
    @SerialName(value = "accessToken") val accessToken: String,
    @SerialName(value = "refreshToken") val refreshToken: String,
    @SerialName(value = "user") val user: UserInfo,
    @SerialName(value = "timestamp") val timestamp: Long,
    @SerialName(value = "message") val message: String? = null
)
