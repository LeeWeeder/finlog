package com.leeweeder.finlog.domain.use_case.account.add_account

import arrow.core.EitherNel
import com.leeweeder.finlog.domain.model.BoundedString
import com.leeweeder.finlog.domain.model.account.ValidAccount
import com.leeweeder.finlog.domain.repository.AccountRepository
import com.leeweeder.finlog.domain.repository.InsertAccountResult
import com.leeweeder.finlog.domain.use_case.account.AccountFormError
import javax.inject.Inject

class AddAccountUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(input: AddAccountInput): EitherNel<AccountFormError, Long> {
        val accountValidationResult = ValidAccount.parse(
            name = input.accountName,
            currencyCode = input.accountCurrencyCode,
            accountType = input.accountType,
            isIncludedInNetBalance = input.accountIsIncludedInNetBalance,
            iconKey = input.accountIconKey,
            decimalPlaces = input.accountDecimalPlaces
        )

        when (accountValidationResult) {
            is Result.Failure -> {
                val boundedStringErrors = accountValidationResult.errors.boundedStringErrors
                if (boundedStringErrors != null) {
                    nameError = when (boundedStringErrors) {
                        BoundedString.BoundedStringError.Blank -> AddAccountError.NameError.BlankName
                        is BoundedString.BoundedStringError.TooLong -> AddAccountError.NameError.TooLong
                    }
                }
                if (accountValidationResult.errors.decimalPlacesNotInRange) {
                }

                is Result.Success -> {
                    when (val insertResult =
                        accountRepository.insert(accountValidationResult.value)) {
                        InsertAccountResult.DuplicateName -> {
                            nameError = AddAccountError.NameError.NameTaken
                        }

                        is InsertAccountResult.Inserted -> return Result.Success(insertResult.id)
                    }
                }
            }

            return Result.Failure(AddAccountErrors(nameError = nameError))
        }
    }