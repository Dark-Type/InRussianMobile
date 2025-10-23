package com.example.inrussian.data.client.auth

import com.example.inrussian.data.client.auth.models.CheckEmailRequest
import com.example.inrussian.data.client.auth.models.CheckEmailResponse
import com.example.inrussian.data.client.auth.models.LoginRequest
import com.example.inrussian.data.client.auth.models.LoginResponse
import com.example.inrussian.data.client.auth.models.RefreshTokenRequest
import com.example.inrussian.data.client.auth.models.StudentRegisterRequest
import com.example.inrussian.data.client.models.PasswordResetRequest
import com.example.inrussian.data.client.models.RecoveryCheckRequest
import com.example.inrussian.data.client.models.RecoveryCheckResponse
import com.example.inrussian.data.client.models.RecoveryEmailRequest
import com.inRussian.responses.auth.TokenResponse
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.Headers
import de.jensklingenberg.ktorfit.http.POST

interface AuthApi {

    @POST("auth/student/register")
    @Headers("No-Auth: true")
    suspend fun register(@Body studentRegisterRequest: StudentRegisterRequest): LoginResponse

    @POST("auth/refresh")
    @Headers("No-Auth: true")
    suspend fun refresh(@Body refresher: RefreshTokenRequest): TokenResponse

    @POST("auth/login")
    @Headers("No-Auth: true")
    suspend fun login(@Body loginRequest: LoginRequest): LoginResponse

    @GET("/check")
    @Headers("No-Auth: true")
    suspend fun checkEmail(@Body email: CheckEmailRequest): CheckEmailResponse

    @POST("password/recovery/request")
    @Headers("No-Auth: true")
    suspend fun recoveryRequest(@Body emailRequest: RecoveryEmailRequest)

    @POST("/password/recovery/check")
    @Headers("No-Auth: true")
    suspend fun recoveryCheck(@Body emailRequest: RecoveryCheckRequest): RecoveryCheckResponse

    @POST("/password/recovery/reset")
    @Headers("No-Auth: true")
    suspend fun recoveryReset(@Body emailRequest: PasswordResetRequest)
}