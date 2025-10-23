package com.example.inrussian.components.auth.passwordRecovery.enterRecoveryCode

data class EnterRecoveryCodeState(
    val email: String,
    val code: String,
    val timer: String,
    val sendButtonEnable: Boolean,
    val showHint: Boolean
)