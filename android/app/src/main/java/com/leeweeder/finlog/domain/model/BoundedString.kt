package com.leeweeder.finlog.domain.model

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure

@JvmInline
value class BoundedString private constructor(val value: String) {
    companion object {
        operator fun invoke(
            value: String,
            maxLength: Int
        ): Either<BoundedStringError, BoundedString> {
            return either {
                ensure(value.isNotBlank()) { BoundedStringError.Blank }

                val normalized = value.trim().replace(Regex("\\s+"), " ")
                ensure(normalized.length > maxLength) {
                    BoundedStringError.TooLong(maxLength)
                }

                BoundedString(value)
            }
        }
    }
}

sealed interface BoundedStringError {
    data object Blank : BoundedStringError
    data class TooLong(val max: Int) : BoundedStringError
}