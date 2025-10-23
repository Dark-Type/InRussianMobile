package com.example.inrussian.components.main.profile

import dev.icerock.moko.resources.StringResource
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import org.example.library.SharedRes

@Serializable
data class User(
    val id: String,
    val email: String,
    val passwordHash: String,
    val phone: String?,
    val role: UserRole = UserRole.USER,
    val systemLanguage: SystemLanguage = SystemLanguage.RUSSIAN,
    val avatarId: String?,
    val status: UserStatus = UserStatus.ACTIVE,
    val lastActivityAt: String?,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class UserProfile(
    val userId: String,
    val surname: String,
    val name: String,
    val patronymic: String?,
    val gender: org.openapitools.client.models.UserProfileModel.Gender = org.openapitools.client.models.UserProfileModel.Gender.MALE,
    val dob: String,
    val dor: String,
    val citizenship: List<String>?,
    val nationality: String?,
    val countryOfResidence: String?,
    val cityOfResidence: String?,
    val countryDuringEducation: String?,
    val periodSpent: org.openapitools.client.models.UserProfileModel.PeriodSpent?,
    val kindOfActivity: String?,
    val education: String?,
    val purposeOfRegister: String?,
    val language: SystemLanguage,
    val languages: List<String>,
    val email: String,
)

@Serializable
data class Badge(
    val id: String,
    val name: String,
    val description: String?,
    val iconUrl: String,
    val badgeType: BadgeType,
    val criteria: JsonElement?,
    val createdAt: String
)

enum class UserRole { USER }

@Serializable
enum class SystemLanguage {
    RUSSIAN, UZBEK, CHINESE, HINDI, TAJIK, ENGLISH
}


enum class UserStatus {
    ACTIVE,
    SUSPENDED,
    DEACTIVATED,
    PENDING_VERIFICATION
}

enum class Gender(val string: StringResource) { MALE(SharedRes.strings.male), FEMALE(SharedRes.strings.female) }
enum class PeriodSpent {
    MONTH_MINUS, MONTH_SIX_MONTHS_MINUS, SIX_MONTHS, YEAR_MINUS, YEAR_YEAR_PLUS, YEAR_PLUS, FIVE_YEAR_PLUS, FIVE_YEARS_PLUS, NEVER
}

enum class BadgeType {
    COURSE_COMPLETION, THEME_COMPLETION, STREAK, ACHIEVEMENT
}

enum class AppTheme { SYSTEM, LIGHT, DARK }

data class ProfileMainState(
    val isLoading: Boolean = true,
    val user: User?,
    val profile: org.openapitools.client.models.UserProfileModel?,
    val badges: List<Badge> = emptyList(),
    val notificationsEnabled: Boolean = false,
    val theme: AppTheme = AppTheme.SYSTEM,
    val isEditThemeOpen: Boolean = false,
) {
    
    val displayName: String get() = "${profile?.surname} ${profile?.name}\n${profile?.patronymic}".ifBlank { "—" }
    
    val registrationDate: String
        get() = profile?.dor ?: user?.createdAt ?: "—"
}

data class EditProfileState(
    val isLoading: Boolean = true,
    val original: org.openapitools.client.models.UserProfileModel?,
    val workingCopy: org.openapitools.client.models.UserProfileModel?,
    val canSave: Boolean = false,
    val isSaving: Boolean = false,
    val isGenderOpen: Boolean = false,
    val isDateOpen: Boolean = false,
    val isCitizenshipOpen: Boolean = false,
    val isNationalityOpen: Boolean = false,
    val isTimeOpen: Boolean = false,
    val isLanguageOpen: Boolean = false,
)

data class StaticTextState(
    val text: String,
    val title: String
)
