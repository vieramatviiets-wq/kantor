package com.example.kantor.data.remote

import com.example.kantor.data.model.ExchangeRateTable
import retrofit2.http.GET

interface NbpApiService {

    @GET("api/exchangerates/tables/A/?format=json")
    suspend fun getExchangeRates(): List<ExchangeRateTable>
}
