package com.example.main.data.use_cases

import com.example.main.domain.entities.Drink

interface GetCocktailListUseCase {
    suspend operator fun invoke(): List<Drink>
}