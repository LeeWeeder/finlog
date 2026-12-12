package com.leeweeder.finlog.domain.repository

import com.leeweeder.finlog.domain.model.account.Account
import com.leeweeder.finlog.domain.model.account.ValidAccount
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    suspend fun insert(account: ValidAccount): InsertAccountResult

    suspend fun update(
        accountId: Long,
        account: ValidAccount
    ): UpdateAccountResult

    suspend fun delete(accountId: Long)

    suspend fun getById(accountId: Long): Account?

    fun observeActiveAccounts(): Flow<List<Account>>
}

sealed interface InsertAccountResult {
    data class Inserted(val id: Long) : InsertAccountResult
    data object DuplicateName : InsertAccountResult
}

sealed interface UpdateAccountResult {
    data object Updated : UpdateAccountResult
    data object NoChange : UpdateAccountResult
    data object DuplicateName : UpdateAccountResult
}