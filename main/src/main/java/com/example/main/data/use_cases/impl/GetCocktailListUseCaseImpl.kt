package com.example.main.data.use_cases.impl

import com.example.main.data.api.CocktailService
import com.example.main.data.repositories.CocktailRepositoryImpl
import com.example.main.data.use_cases.GetCocktailListUseCase
import com.example.main.domain.entities.Drink
import com.example.main.domain.repositories.CocktailRepository

class GetCocktailListUseCaseImpl : GetCocktailListUseCase {
    private val repository: CocktailRepository = CocktailRepositoryImpl(CocktailService.createApi())

    override suspend operator fun invoke(): List<Drink> = repository.getNonAlcoholCocktails()
}