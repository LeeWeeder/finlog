package com.leeweeder.finlog.data.repository

import android.database.sqlite.SQLiteConstraintException
import com.leeweeder.finlog.data.dao.AccountDao
import com.leeweeder.finlog.data.entity.AccountEntity
import com.leeweeder.finlog.data.entity.toDomain
import com.leeweeder.finlog.domain.model.account.Account
import com.leeweeder.finlog.domain.model.account.ValidAccount
import com.leeweeder.finlog.domain.repository.AccountRepository
import com.leeweeder.finlog.domain.repository.InsertAccountResult
import com.leeweeder.finlog.domain.repository.UpdateAccountResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class AccountRepositoryImpl @Inject constructor(
    private val accountDao: AccountDao
) : AccountRepository {
    override suspend fun insert(account: ValidAccount): InsertAccountResult {
        try {
            return InsertAccountResult.Inserted(
                accountDao.insert(
                    AccountEntity(
                        type = account.accountType,
                        currencyCode = account.currencyCode,
                        name = account.name.value,
                        isIncludedInNetBalance = account.isIncludedInNetBalance,
                        iconKey = account.iconKey,
                        decimalPlaces = account.decimalPlaces
                    )
                )
            )
        } catch (_: SQLiteConstraintException) {
            return InsertAccountResult.DuplicateName
        }
    }

    override suspend fun update(
        accountId: Long,
        account: ValidAccount
    ): UpdateAccountResult {
        try {
            val result = accountDao.update(
                accountId = accountId,
                accountType = account.accountType,
                newName = account.name.value,
                currencyCode = account.currencyCode,
                decimalPlaces = account.decimalPlaces,
                isIncludedInNetBalance = account.isIncludedInNetBalance,
                iconKey = account.iconKey,
            )

            return when (result) {
                0 -> UpdateAccountResult.NoChange
                1 -> UpdateAccountResult.Updated
                else -> throw IllegalStateException("More than one (1) account was updated by the update dao.")
            }
        } catch (_: SQLiteConstraintException) {
            return UpdateAccountResult.DuplicateName
        }
    }

    override suspend fun delete(accountId: Long) {
        accountDao.delete(accountId)
    }

    override suspend fun getById(accountId: Long): Account? {
        return accountDao.getById(accountId)?.toDomain()
    }

    override fun observeActiveAccounts(): Flow<List<Account>> {
        return accountDao.observeActive().map { accounts -> accounts.map { it.toDomain() } }
    }
}