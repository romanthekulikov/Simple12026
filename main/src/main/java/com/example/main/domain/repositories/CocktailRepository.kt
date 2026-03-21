package com.example.main.domain.repositories

import com.example.main.domain.entities.Drink

interface CocktailRepository {
    suspend fun getNonAlcoholCocktails(): List<Drink>
}