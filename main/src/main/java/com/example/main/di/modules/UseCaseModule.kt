package com.example.main.di.modules

import com.example.main.data.use_cases.GetCocktailListUseCase
import com.example.main.data.use_cases.GetUserListUseCase
import com.example.main.data.use_cases.impl.GetCocktailListUseCaseImpl
import com.example.main.data.use_cases.impl.GetUserListUseCaseImpl
import dagger.Binds
import dagger.Module

// Модуль даггера для юзкейсов. Это интерфейс, так как содержит в себе ф-и по доставке
// зависимостей при помощи аннотации @Binds
@Module
interface UseCaseModule {

    // Аннотация @Binds позволяет создавать объекты на основе интерфейса и его реализации
    // без дополнительного кода создания этого обхекта.
    @Binds
    fun bindGetUserListUseCase(getUserListUseCaseImpl: GetUserListUseCaseImpl): GetUserListUseCase

    @Binds
    fun bindGetCocktailListUseCase(getCocktailListUseCaseImpl: GetCocktailListUseCaseImpl): GetCocktailListUseCase

}