package com.example.greetingcard.data.remote

import retrofit2.http.GET

interface QuoteApi {

    @GET("quotes/random")
    suspend fun randomQuote(): DummyJsonQuote
}
