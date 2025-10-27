package com.example.inrussian.data.client.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest (
    val email: String,

    val password: String
)
