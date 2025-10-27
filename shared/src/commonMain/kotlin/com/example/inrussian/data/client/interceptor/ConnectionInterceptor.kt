package com.example.inrussian.data.client.interceptor

import com.example.inrussian.domain.common.failure.NoConnectionFailure
import com.example.inrussian.platformInterfaces.ConnectionChecker
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpClientPlugin
import io.ktor.client.request.HttpRequestPipeline
import io.ktor.util.AttributeKey

class ConnectionInterceptor(
    private val connectionChecker: ConnectionChecker
) {

    object Config {
        var connectionChecker: ConnectionChecker? = null
    }

    companion object Plugin : HttpClientPlugin<Config, ConnectionInterceptor> {

        private const val KEY = "ConnectionInterceptor"

        override val key: AttributeKey<ConnectionInterceptor>
            get() = AttributeKey(KEY)

        override fun prepare(block: Config.() -> Unit): ConnectionInterceptor {
            val config = Config.apply(block)

            return ConnectionInterceptor(
                connectionChecker = config.connectionChecker
                    ?: throw NullPointerException("missed connectionChecker")
            )
        }

        override fun install(
            plugin: ConnectionInterceptor, scope: HttpClient
        ) {
            scope.requestPipeline.intercept(HttpRequestPipeline.Before) {
                if (!plugin.connectionChecker.check()) {
                    throw NoConnectionFailure()
                }
                proceedWith(subject)
            }
        }

    }

}