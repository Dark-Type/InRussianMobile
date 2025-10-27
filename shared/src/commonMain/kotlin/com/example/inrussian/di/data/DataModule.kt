package com.example.inrussian.di.data

import com.example.inrussian.data.client.auth.AuthApi
import com.example.inrussian.data.client.auth.createAuthApi
import com.example.inrussian.data.client.interceptor.BackendErrorInterceptor
import com.example.inrussian.data.client.interceptor.ConnectionInterceptor
import com.example.inrussian.domain.usecase.GetBearerTokensUseCase
import com.example.inrussian.domain.usecase.RefreshTokenUseCase
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val dataModule = module {
    single<HttpClient> {
        HttpClient {
            install(BackendErrorInterceptor)
            /*HttpResponseValidator {
                validateResponse { response ->
                    val statusCode = response.status.value
                    if (statusCode !in 100..399) {
                        throw when (statusCode) {
                            in 400..499 -> ClientRequestException(response, "Client error")
                            in 500..599 -> ServerResponseException(response, "Server error")
                            else -> ResponseException(response, "Unhandled error")
                        }
                    }
                }
            }*/
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }

            install(Logging)

            install(ConnectionInterceptor) {
                connectionChecker = get()
            }

            install(Auth) {
                bearer {
                    refreshTokens {
                        get<RefreshTokenUseCase>().execute()?.let {
                            BearerTokens(
                                it.accessToken,
                                it.refreshToken
                            )
                        }
                    }
                    loadTokens {
                        get<GetBearerTokensUseCase>().execute()?.let {
                            BearerTokens(
                                accessToken = it.accessToken,
                                refreshToken = it.refreshToken
                            )
                        }
                    }
                    sendWithoutRequest { request ->
                        val skip = request.headers["No-Auth"] == "true"
                        if (skip) {
                            request.headers.remove("No-Auth")
                            false
                        } else {
                            true
                        }
                    }
                }
            }

            install(DefaultRequest) {
                header(HttpHeaders.ContentType, ContentType.Application.Json)
            }
        }
    }
    single<Ktorfit> {
        Ktorfit.Builder()
            .baseUrl("http://10.0.2.2/api/")
            .httpClient(client = get())
            .build()
    }

    single<AuthApi> {
        val ktorfit: Ktorfit = get()
        ktorfit.createAuthApi()
    }
}
