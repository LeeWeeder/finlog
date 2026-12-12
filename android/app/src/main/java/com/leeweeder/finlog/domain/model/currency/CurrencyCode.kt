package com.leeweeder.finlog.domain.model.currency

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import java.util.Locale

@JvmInline
value class CurrencyCode private constructor(val value: String) {
    companion object {
        const val MIN_LENGTH = 2
        const val MAX_LENGTH = 8

        operator fun invoke(value: String): Either<CurrencyCodeError, CurrencyCode> {
            return either {
                val normalized = value.trim().uppercase(Locale.ROOT)
                ensure(normalized.isNotEmpty()) { CurrencyCodeError.Blank }
                ensure(normalized.all { it in 'A'..'Z' || it in '0'..'9' }) {
                    CurrencyCodeError.InvalidCharacters
                }
                ensure(normalized.length in MIN_LENGTH..MAX_LENGTH) {
                    CurrencyCodeError.InvalidLength
                }

                CurrencyCode(normalized)
            }
        }
    }
}

sealed interface CurrencyCodeError {
    data object Blank : CurrencyCodeError
    data object InvalidLength : CurrencyCodeError
    data object InvalidCharacters : CurrencyCodeError
}