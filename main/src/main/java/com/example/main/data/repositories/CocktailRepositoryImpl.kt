package com.example.main.data.repositories

import android.util.Log
import com.example.main.data.api.CocktailApi
import com.example.main.domain.entities.Drink
import com.example.main.domain.repositories.CocktailRepository
import java.lang.Exception

class CocktailRepositoryImpl(private val api: CocktailApi) : CocktailRepository {

    override suspend fun getNonAlcoholCocktails(): List<Drink> {
        try {
            return api.getNonAlcoholicDrinks().drinks
        } catch (e: Exception) {
            Log.e("CocktailRepositoryImpl", e.stackTraceToString())
            return emptyList()
        }

    }
}