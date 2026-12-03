package com.example.kantor.data.model

data class ExchangeRateTable(
    val table: String,
    val no: String,
    val effectiveDate: String,
    val rates: List<CurrencyRate>
)
