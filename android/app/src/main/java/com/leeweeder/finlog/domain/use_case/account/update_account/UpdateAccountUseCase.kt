package com.leeweeder.finlog.domain.use_case.account.update_account

import com.leeweeder.finlog.domain.repository.AccountRepository
import javax.inject.Inject

class UpdateAccountUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(): Result<>
}


data class UpdateAccountErrors(

)