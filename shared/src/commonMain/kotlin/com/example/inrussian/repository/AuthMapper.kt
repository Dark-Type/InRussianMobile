package com.example.inrussian.repository

import com.example.inrussian.data.client.auth.models.LoginRequest
import com.example.inrussian.data.client.auth.models.LoginResponse
import com.example.inrussian.data.client.auth.models.StudentRegisterRequest
import com.example.inrussian.domain.models.models.auth.AuthResponseModel
import com.example.inrussian.domain.models.models.auth.LoginModel
import com.example.inrussian.domain.models.models.auth.RegisterModel
import com.example.inrussian.domain.models.models.auth.UserModel
import org.openapitools.client.models.UserInfo

fun LoginModel.toLoginRequest() = LoginRequest(email = email, password = password)
fun LoginResponse.toAuthResponseModel() = AuthResponseModel(
    success = success,
    accessToken = accessToken,
    refreshToken = refreshToken,
    user = user.toUserInfo(),
    message = message.toString(),
    timestamp = timestamp
)

fun UserInfo.toUserInfo() = UserModel(
    id = id,
    email = email,
    role = role,
    phone = phone,
    systemLanguage = systemLanguage,
    status = status
)

fun RegisterModel.toRegisterModel() = StudentRegisterRequest(
    email = email,
    password = password,
    phone = phone,
    systemLanguage = systemLanguage.toString()
)