package com.leeweeder.finlog.domain.use_case.account.update_account

import com.leeweeder.finlog.domain.model.account.AccountType
import com.leeweeder.finlog.domain.model.currency.CurrencyCode

data class UpdateAccountInput(
    val accountId: Long,
    val accountName: String,
    val accountCurrencyCode: CurrencyCode,
    val accountType: AccountType,
    val isIncludedInNetBalance: Boolean,
    val iconKey: String,
    val decimalPlaces: String
)