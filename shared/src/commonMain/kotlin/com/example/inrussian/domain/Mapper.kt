package com.example.inrussian.domain

import com.example.inrussian.components.auth.register.RegisterComponent
import com.example.inrussian.components.main.profile.UserProfile
import com.example.inrussian.components.onboarding.citizenship.CitizenshipComponent
import com.example.inrussian.components.onboarding.education.EducationComponent
import com.example.inrussian.components.onboarding.language.LanguageComponent
import com.example.inrussian.components.onboarding.personalData.PersonalDataComponent
import com.example.inrussian.domain.models.models.auth.RegisterModel
import com.example.inrussian.domain.models.models.auth.SystemLanguage
import com.example.inrussian.domain.models.models.auth.Tokens
import com.example.inrussian.stores.auth.register.RegisterStoreFactory.Companion.parseToIso
import com.inRussian.responses.auth.TokenResponse
import org.openapitools.client.models.UserProfileModel
import kotlin.time.Clock.System.now
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
fun statesToUserProfile(
    personalDataState: PersonalDataComponent.State,
    citizenshipState: CitizenshipComponent.State,
    educationState: EducationComponent.State,
    registerState: RegisterComponent.State,
) =
    UserProfile(
        surname = personalDataState.surname,
        name = personalDataState.name,
        patronymic = personalDataState.patronymic,
        gender = UserProfileModel.Gender.valueOf(
            personalDataState.gender.name
        ),
        dob = parseToIso(personalDataState.birthDate),
        dor = now().toString(),
        citizenship = citizenshipState.citizenship,
        nationality = citizenshipState.nationality,
        countryOfResidence = citizenshipState.countryOfResidence,
        cityOfResidence = citizenshipState.cityOfResidence,
        countryDuringEducation = citizenshipState.countryDuringEducation,
        periodSpent = UserProfileModel.PeriodSpent.valueOf(
            citizenshipState.timeSpentInRussia?.name ?: ""
        ),
        kindOfActivity = educationState.kindOfActivity,
        education = educationState.education,
        purposeOfRegister = educationState.purposeOfRegistration,
        email = registerState.email,
        userId = TODO(),
        language = TODO(),
        languages = TODO(),
    )

fun statesToRegisterModel(
    personalDataState: PersonalDataComponent.State,
    registerState: RegisterComponent.State,
    languageState: LanguageComponent.State
) =
    RegisterModel(
        email = registerState.email,
        password = registerState.password,
        phone = personalDataState.phoneNumber,
        systemLanguage = SystemLanguage.valueOf(
            languageState.selectedLanguage
        )
    )

fun TokenResponse.toTokens() = Tokens(
    accessToken = accessToken,
    refreshToken = refreshToken
)