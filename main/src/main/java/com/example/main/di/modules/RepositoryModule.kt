package com.example.main.di.modules

import com.example.main.data.repositories.CocktailRepositoryImpl
import com.example.main.domain.repositories.CocktailRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

// Модуль даггера для предоставления репозитория.
@Module
interface RepositoryModule {

    // Данная ф-я помечена аннотацией @Singleton, что позволяет даггеру не создавать
    // этот объект заново для каждого требуемого места, а создать один раз и отдавать
    // уже созданный объект класса
    @Singleton
    @Binds
    fun bindCocktailRepository(cocktailRepositoryImpl: CocktailRepositoryImpl): CocktailRepository
}