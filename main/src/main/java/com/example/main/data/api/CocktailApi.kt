package com.example.main.data.api

import com.example.main.data.api.models.DrinksListApi
import retrofit2.http.GET

interface CocktailApi {

    @GET("/api/json/v1/1/filter.php?a=Non_Alcoholic")
    suspend fun getNonAlcoholicDrinks(): DrinksListApi
}