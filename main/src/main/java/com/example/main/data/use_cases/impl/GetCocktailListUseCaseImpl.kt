package com.example.main.data.use_cases.impl

import com.example.main.data.use_cases.GetCocktailListUseCase
import com.example.main.domain.entities.Drink
import com.example.main.domain.repositories.CocktailRepository
import javax.inject.Inject

// Чтобы даггер знал, что при создании объекта необходимо инжектировать
// в него(дать аргументы), используется аннотация @Inject накладываемая на конструктор класса.
// Приминение @Inject на конструктор класса возможно только когда создание объекта и
// необходимые для его создания аргументы описаны в модулях даггера, например как здесь:
// Создание GetCocktailListUseCase описано в UseCaseModule, а CocktailRepository
// в RepositoryModule.
class GetCocktailListUseCaseImpl @Inject constructor(
    val repository: CocktailRepository,
) : GetCocktailListUseCase {

    override suspend operator fun invoke(): List<Drink> = repository.getNonAlcoholCocktails()
}