package com.example.inrussian.utils

import co.touchlab.kermit.Logger
import com.example.inrussian.domain.models.ErrorType
import dev.icerock.moko.resources.StringResource
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.example.library.SharedRes

object ErrorDecoder {
    fun toErrorType(errorBody: String): Nothing {
        val error = try {
            Json.decodeFromString<ErrorResponse>(errorBody).error
        } catch (e: Throwable) {
            Json.decodeFromString<ValidationErrorResponse>(errorBody).errors.first().message
        } catch (e: Throwable) {
            Logger.i { e.message.toString() }
        }

        throw when (error) {
            "Invalid email or password" -> ErrorType.InvalidEmail
            "{email.invalid}" -> ErrorType.InvalidEmail
            "{password.special}" -> ErrorType.InvalidPassword
            "{password.digit}" -> ErrorType.InvalidPassword
            "{phone.invalid}" -> ErrorType.InvalidPhone
            "User with this email already exists" -> ErrorType.EmailExist
            else -> ErrorType.OtherErrors
        }
    }

    fun decode(errorType: ErrorType): StringResource {
        return when (errorType) {
            ErrorType.InvalidConfirmPassword -> SharedRes.strings.invalid_confirm_password
            ErrorType.InvalidEmail -> SharedRes.strings.invalid_email
            ErrorType.InvalidPassword -> SharedRes.strings.invalid_password
            ErrorType.UnAuthorize -> SharedRes.strings.my_string
            ErrorType.IncorrectCode -> SharedRes.strings.my_string
            ErrorType.OtherErrors -> SharedRes.strings.my_string
            ErrorType.InvalidPhone -> SharedRes.strings.invalid_phone
            ErrorType.EmailExist -> SharedRes.strings.invalid_email
            ErrorType.InvalidRefreshToken -> TODO()
        }
    }
}

@Serializable
data class ErrorResponse(
    val success: Boolean,
    val error: String?,
    val timestamp: Long?
)

@Serializable
data class ValidationErrorResponse(
    val errors: List<FieldError>
)


@Serializable
data class FieldError(
    val field: String,
    val code: String,
    val message: String
)