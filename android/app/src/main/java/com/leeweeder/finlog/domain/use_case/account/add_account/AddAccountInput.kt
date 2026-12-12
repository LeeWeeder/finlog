package com.leeweeder.finlog.domain.use_case.account.add_account

import com.leeweeder.finlog.domain.model.account.AccountType
import com.leeweeder.finlog.domain.model.currency.CurrencyCode

data class AddAccountInput(
    val accountName: String,
    val accountCurrencyCode: CurrencyCode,
    val accountType: AccountType,
    val accountIsIncludedInNetBalance: Boolean,
    val accountIconKey: String,
    val accountDecimalPlaces: Int
)