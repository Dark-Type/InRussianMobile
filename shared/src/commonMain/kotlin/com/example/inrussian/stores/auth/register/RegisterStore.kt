package com.example.inrussian.stores.auth.register

import com.arkivanov.mvikotlin.core.store.Store
import com.example.inrussian.components.auth.register.RegisterComponent
import com.example.inrussian.models.ErrorKey
import com.example.inrussian.components.onboarding.citizenship.CitizenshipComponent
import com.example.inrussian.components.onboarding.education.EducationComponent
import com.example.inrussian.components.onboarding.language.LanguageComponent
import com.example.inrussian.components.onboarding.personalData.PersonalDataComponent
import dev.icerock.moko.resources.StringResource
import kotlinx.serialization.Serializable

interface RegisterStore : Store<RegisterStore.Intent, RegisterStore.State, RegisterStore.Label> {
    sealed class Intent {
        data object SignUpClick : Intent()

        data class UpdateRegister(val state: RegisterComponent.State) : Intent()

        data class UpdateCitizenship(val state: CitizenshipComponent.State) : Intent()

        data class UpdateEducation(val state: EducationComponent.State) : Intent()

        data class UpdateLanguage(val state: LanguageComponent.State) : Intent()

        data class UpdatePersonalData(val state: PersonalDataComponent.State) : Intent()
    }

    data class State(
        val registerState: RegisterComponent.State? = null,
        val languageState: LanguageComponent.State? = null,
        val citizenshipState: CitizenshipComponent.State? = null,
        val educationState: EducationComponent.State? = null,
        val personalDataState: PersonalDataComponent.State? = null,
        val loading: Boolean = false
    )

    sealed interface Action {}

    sealed interface Msg {
        data object Loading : Msg

        data class UpdateCitizenship(val state: CitizenshipComponent.State) : Msg

        data class UpdateRegister(val state: RegisterComponent.State) : Msg

        data class UpdateEducation(val state: EducationComponent.State) : Msg

        data class UpdateLanguage(val state: LanguageComponent.State) : Msg

        data class UpdatePersonalData(val state: PersonalDataComponent.State) : Msg

        data object Confirm : Msg

    }

    sealed interface Label {
        data object SubmittedSuccessfully : Label
    }


}