package com.example.inrussian.domain.models.models

import kotlinx.serialization.Serializable

@Serializable
data class TaskCountRequest(
    val count: Long
)
