package com.leeweeder.finlog.domain.model.account

import arrow.core.Either
import com.leeweeder.finlog.domain.model.BoundedString
import com.leeweeder.finlog.domain.model.BoundedStringError

@JvmInline
value class AccountName private constructor(val value: String) {
    companion object {
        const val MAX_LENGTH = 20

        operator fun invoke(name: String): Either<BoundedStringError, AccountName> =
            BoundedString(name, MAX_LENGTH).map { AccountName(it.value) }
    }
}
