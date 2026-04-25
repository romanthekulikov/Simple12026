package com.example.main.data.repositories

import android.util.Log
import com.example.main.data.api.CocktailApi
import com.example.main.domain.entities.Drink
import com.example.main.domain.repositories.CocktailRepository
import javax.inject.Inject

// Чтобы даггер знал, что при создании объекта необходимо инжектировать
// в него(дать аргументы), используется аннотация @Inject накладываемая на конструктор класса.
// Приминение @Inject на конструктор класса возможно только когда создание объекта и
// необходимые для его создания аргументы описаны в модулях даггера
class CocktailRepositoryImpl @Inject constructor(
    private val api: CocktailApi,
) : CocktailRepository {

    override suspend fun getNonAlcoholCocktails(): List<Drink> {
        try {
            return api.getNonAlcoholicDrinks().drinks
        } catch (e: Exception) {
            Log.e("CocktailRepositoryImpl", e.stackTraceToString())
            return emptyList()
        }
    }
}