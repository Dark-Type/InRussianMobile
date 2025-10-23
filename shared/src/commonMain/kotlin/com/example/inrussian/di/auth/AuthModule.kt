package com.example.inrussian.di.auth

import com.example.inrussian.data.client.apis.DefaultApi
import com.example.inrussian.data.client.auth.AuthRepositoryImpl
import com.example.inrussian.repository.auth.AuthRepository
import org.koin.dsl.module

val authModule = module {
    single<DefaultApi> { DefaultApi(userConfigurationStorage = get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
}
