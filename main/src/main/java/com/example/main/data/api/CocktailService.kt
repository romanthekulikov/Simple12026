package com.example.main.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object CocktailService {
    private const val BASE_URL = "https://www.thecocktaildb.com"

    fun createApi(): CocktailApi {
        val factory = GsonConverterFactory.create()
        return Retrofit.Builder()
            .addConverterFactory(factory)
            .baseUrl(BASE_URL)
            .build()
            .create(CocktailApi::class.java)
    }
}