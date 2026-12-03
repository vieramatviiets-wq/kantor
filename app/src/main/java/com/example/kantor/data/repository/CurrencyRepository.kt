package com.example.kantor.data.repository

import com.example.kantor.data.model.ExchangeRateTable
import com.example.kantor.data.remote.RetrofitClient

class CurrencyRepository {

    suspend fun getExchangeRates(): ExchangeRateTable {
        return RetrofitClient.api
            .getExchangeRates()
            .first()
    }
}
