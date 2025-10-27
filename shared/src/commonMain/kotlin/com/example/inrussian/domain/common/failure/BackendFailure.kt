package com.example.inrussian.domain.common.failure

import kotlinx.io.IOException

sealed class CommonBackendFailure(
    message: String? = null,
    cause: Throwable? = null,
    val code: Int?,
) : IOException(message ?: cause?.message, cause)

class NoConnectionFailure(
    message: String? = null,
    cause: Throwable? = null,
    code: Int? = null,
) : CommonBackendFailure(message, cause, code)

class BackendFailure(
    message: String? = null,
    cause: Throwable? = null,
    code: Int? = null,
) : CommonBackendFailure(message, cause, code)

class UnauthorizedFailure(
    message: String? = null,
    cause: Throwable? = null
) : CommonBackendFailure(message, cause, 401)

class ForbiddenFailure(
    message: String? = null,
    cause: Throwable? = null
) : CommonBackendFailure(message, cause, 403)

class BadRequestFailure(
    message: String? = null,
    cause: Throwable? = null
) : CommonBackendFailure(message, cause, 400)

class NotFoundFailure(
    message: String? = null,
    cause: Throwable? = null
) : CommonBackendFailure(message, cause, 404)

class ConflictFailure(
    message: String? = null,
    cause: Throwable? = null
) : CommonBackendFailure(message, cause, 409)

class UnknownFailure(
    message: String? = null,
    cause: Throwable? = null,
    code: Int? = null,
) : CommonBackendFailure(message, cause, code)
