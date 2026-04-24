package com.example.greetingcard.data.remote

import com.google.gson.annotations.SerializedName

data class DummyJsonQuote(
    @SerializedName("quote") val quote: String,
    @SerializedName("author") val author: String,
)
