package com.leeweeder.finlog.domain.model.account

import arrow.core.EitherNel
import arrow.core.raise.ExperimentalRaiseAccumulateApi
import arrow.core.raise.context.accumulate
import arrow.core.raise.context.bindOrAccumulate
import arrow.core.raise.context.either
import arrow.core.raise.context.ensureOrAccumulate
import com.leeweeder.finlog.domain.model.BoundedStringError
import com.leeweeder.finlog.domain.model.currency.CurrencyCode
import com.leeweeder.finlog.domain.use_case.account.AccountFormError

@ConsistentCopyVisibility
data class ValidAccount private constructor(
    val name: AccountName,
    val currencyCode: CurrencyCode,
    val accountType: AccountType,
    val isIncludedInNetBalance: Boolean,
    val iconKey: String,
    val decimalPlaces: Int
) {
    companion object {
        const val MAX_DECIMAL_PLACES = 18

        @OptIn(ExperimentalRaiseAccumulateApi::class)
        operator fun invoke(
            rawName: String,
            currencyCode: CurrencyCode,
            accountType: AccountType,
            isIncludedInNetBalance: Boolean,
            iconKey: String,
            decimalPlaces: Int
        ): EitherNel<AccountFormError, ValidAccount> {
            return either {
                accumulate {
                    ensureOrAccumulate(isDecimalPlacesInRange(decimalPlaces)) {
                        AccountFormError.DecimalPlacesNotInRange
                    }
                    val name by AccountName(rawName).mapLeft { error ->
                        when (error) {
                            BoundedStringError.Blank -> AccountFormError.NameError.BlankName
                            is BoundedStringError.TooLong -> AccountFormError.NameError.TooLong
                        }
                    }.bindOrAccumulate()

                    ValidAccount(
                        name = name,
                        currencyCode = currencyCode,
                        accountType = accountType,
                        isIncludedInNetBalance = isIncludedInNetBalance,
                        iconKey = iconKey,
                        decimalPlaces = decimalPlaces
                    )
                }
            }
        }

        fun isDecimalPlacesInRange(value: Int) = value in 0..MAX_DECIMAL_PLACES
    }
}