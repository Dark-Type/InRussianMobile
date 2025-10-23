package com.example.inrussian.data.client.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class StudentRegisterRequest(
    val email: String,
    val password: String,
    val systemLanguage: String,
    val phone: String? = null
)
