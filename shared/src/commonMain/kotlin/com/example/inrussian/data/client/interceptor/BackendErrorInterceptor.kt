package com.example.inrussian.data.client.interceptor

import com.example.inrussian.data.client.models.HttpURLConnection
import com.example.inrussian.data.client.models.HttpURLConnection.BACKEND_FAILURE_STATUS_CODE_FROM
import com.example.inrussian.data.client.models.HttpURLConnection.BACKEND_FAILURE_STATUS_CODE_TO
import com.example.inrussian.domain.common.failure.BackendFailure
import com.example.inrussian.domain.common.failure.BadRequestFailure
import com.example.inrussian.domain.common.failure.ConflictFailure
import com.example.inrussian.domain.common.failure.ForbiddenFailure
import com.example.inrussian.domain.common.failure.NotFoundFailure
import com.example.inrussian.domain.common.failure.UnauthorizedFailure
import com.example.inrussian.domain.common.failure.UnknownFailure
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpClientPlugin
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.util.AttributeKey

class BackendErrorInterceptor {

    companion object Plugin : HttpClientPlugin<Unit, BackendErrorInterceptor> {

        private const val KEY = "BackendErrorInterceptor"

        override val key: AttributeKey<BackendErrorInterceptor>
            get() = AttributeKey(KEY)

        override fun prepare(block: Unit.() -> Unit): BackendErrorInterceptor {
            return BackendErrorInterceptor()
        }

        override fun install(
            plugin: BackendErrorInterceptor, scope: HttpClient
        ) {
            scope.config {
                HttpResponseValidator {
                    validateResponse { response ->
                        val statusCode = response.status.value
                        if (statusCode !in 100..399) {
                            val error: Throwable = response.body()
                            throw when (statusCode) {
                                HttpURLConnection.HTTP_UNAUTHORIZED -> {
                                    UnauthorizedFailure(error.message.toString())
                                }

                                HttpURLConnection.HTTP_FORBIDDEN -> ForbiddenFailure(
                                    response.body()
                                )

                                HttpURLConnection.HTTP_BAD_REQUEST -> BadRequestFailure(
                                    error.message.toString()
                                )

                                HttpURLConnection.HTTP_NOT_FOUND -> NotFoundFailure(
                                    error.message.toString()
                                )

                                HttpURLConnection.HTTP_CONFLICT -> ConflictFailure(
                                    error.message.toString()
                                )

                                in BACKEND_FAILURE_STATUS_CODE_FROM..BACKEND_FAILURE_STATUS_CODE_TO -> {
                                    BackendFailure(error.message.toString(), code = statusCode)
                                }

                                else -> UnknownFailure(error.message.toString(), code = statusCode)
                            }
                        }
                    }
                }
            }
        }
    }
}