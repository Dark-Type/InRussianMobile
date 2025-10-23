package com.example.inrussian.data.client.auth.models

import kotlinx.serialization.Serializable

@Serializable
data class CheckEmailResponse(
    val isHaveEmail: Boolean,
)