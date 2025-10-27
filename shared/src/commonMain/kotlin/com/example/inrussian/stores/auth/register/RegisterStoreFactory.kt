package com.example.inrussian.stores.auth.register

import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.SimpleBootstrapper
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.example.inrussian.stores.auth.register.RegisterStore.Intent
import com.example.inrussian.stores.auth.register.RegisterStore.Label
import com.example.inrussian.stores.auth.register.RegisterStore.Msg
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.Confirm
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.Loading
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateCitizenship
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateEducation
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateLanguage
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdatePersonalData
import com.example.inrussian.stores.auth.register.RegisterStore.Msg.UpdateRegister
import com.example.inrussian.stores.auth.register.RegisterStore.State
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlin.time.ExperimentalTime

class RegisterStoreFactory(
    private val storeFactory: StoreFactory,
    private val executorImpl: StoreExecutorImpl,
) {
    fun create(): RegisterStore =
        object : RegisterStore, Store<Intent, State, Label> by storeFactory.create(
            name = "RegisterStore",
            initialState = State(),
            bootstrapper = SimpleBootstrapper(),
            executorFactory = {
                executorImpl
            },
            reducer = ReducerImpl,
        ) {}

    private object ReducerImpl : Reducer<State, Msg> {
        override fun State.reduce(msg: Msg): State = when (msg) {
            Confirm -> copy(loading = true)
            is UpdateCitizenship -> copy(citizenshipState = msg.state)
            is UpdateEducation -> copy(educationState = msg.state)
            is UpdateLanguage -> copy(languageState = msg.state)
            is UpdatePersonalData -> copy(personalDataState = msg.state)
            Loading -> copy(loading = false)
            is UpdateRegister -> copy(registerState = msg.state)
        }
    }

    companion object {

        @OptIn(ExperimentalTime::class)
        fun parseToIso(input: String): String {
            val parts = input.split("-")
            require(parts.size == 3) { "Неверный формат даты: $input" }

            val day = parts[0].toInt()
            val month = parts[1].toInt()
            val year = parts[2].toInt()

            val localDate = LocalDate(year, month, day)

            val instant = localDate.atStartOfDayIn(TimeZone.UTC)

            return instant.toString()
        }
    }
}
