package com.example.main.di.modules

import com.example.main.data.api.CocktailApi
import com.example.main.data.api.CocktailService
import dagger.Module
import dagger.Provides

// Модуль даггера для предоставления объектов api. Этот модуль является объектом(object),
// так как в нем описаны ф-и с реализацией того, как создавать объект:
// мы сами здесь делаем return.
@Module
object ApiModule {

    // Аннотация @Provides описывает какой объект предоставляет эта ф-я и как его создать.
    // Полезно, когда у класса объекта нет интерфейса или при его создании используется
    // дополнительная логика.
    @Provides
    fun provideCocktailApi(): CocktailApi {
        return CocktailService.createApi()
    }
}