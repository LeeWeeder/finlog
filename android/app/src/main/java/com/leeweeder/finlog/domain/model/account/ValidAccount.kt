package com.leeweeder.finlog.domain.model.account

import arrow.core.EitherNel
import arrow.core.raise.context.either
import arrow.core.raise.context.ensureOrAccumulate
import com.leeweeder.finlog.domain.model.currency.CurrencyCode
import com.leeweeder.finlog.domain.use_case.account.AccountFormError
import com.leeweeder.finlog.domain.util.Util

data class ValidAccount(
    val name: AccountName,
    val currencyCode: CurrencyCode,
    val accountType: AccountType,
    val isIncludedInNetBalance: Boolean,
    val iconKey: String,
    val decimalPlaces: Int
) {
    init {
        require(isDecimalPlacesInRange(decimalPlaces)) {
            "Decimal places should be more than or equal to 0 up to $MAX_DECIMAL_PLACES. ${
                Util.useParseText(
                    "ValidAccount"
                )
            }"
        }
    }

    companion object {
        const val MAX_DECIMAL_PLACES = 18

        operator fun invoke(

        )

        fun isDecimalPlacesInRange(value: Int) = value in 0..<MAX_DECIMAL_PLACES

        fun parse(
            name: String,
            currencyCode: CurrencyCode,
            accountType: AccountType,
            isIncludedInNetBalance: Boolean,
            iconKey: String,
            decimalPlaces: Int
        ): EitherNel<AccountFormError, ValidAccount> {
            return either {
                ensureOrAccumulate()
                var errors = ValidAccountErrors(
                    decimalPlacesNotInRange = isDecimalPlacesInRange(decimalPlaces),
                    boundedStringErrors = null
                )

                val accountNameResult = AccountName.parse(name)
                if (accountNameResult is Result.Failure) {
                    errors = errors.copy(boundedStringErrors = accountNameResult.errors)
                }

                if (errors.hasErrors) return Result.Failure(errors)

                return Result.Success(
                    ValidAccount(
                        name = (accountNameResult as Result.Success).value,
                        currencyCode = currencyCode,
                        accountType = accountType,
                        isIncludedInNetBalance = isIncludedInNetBalance,
                        iconKey = iconKey,
                        decimalPlaces = decimalPlaces
                    )
                )
            }
        }
    }
}