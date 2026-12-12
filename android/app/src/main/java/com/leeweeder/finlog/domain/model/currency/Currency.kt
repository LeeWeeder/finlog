package com.leeweeder.finlog.domain.model.currency

@ConsistentCopyVisibility
data class Currencies private constructor(
    private val fiatCurrencies: List<Currency.FiatCurrency>,
    private val cryptoCurrencies: List<Currency.CryptoCurrency>
) {
    constructor(
        fiatCurrencies: Set<Currency.FiatCurrency>,
        cryptoCurrency: Set<Currency.CryptoCurrency>
    ) : this(fiatCurrencies.toList(), cryptoCurrency.toList())

    val values: List<Currency>
        get() = fiatCurrencies + cryptoCurrencies
}

sealed interface Currency {
    val code: CurrencyCode
    val name: String

    data class FiatCurrency(
        override val code: CurrencyCode,
        override val name: String,
        val digits: Int
    ) : Currency

    data class CryptoCurrency(
        override val code: CurrencyCode,
        override val name: String
    ) : Currency

}