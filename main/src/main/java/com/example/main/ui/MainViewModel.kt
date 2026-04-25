package com.example.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.main.data.use_cases.GetCocktailListUseCase
import com.example.main.di.MainComponent
import com.example.main.domain.entities.Drink
import javax.inject.Inject

class MainViewModel : ViewModel() {
    // Аннотация @Inject подсказывает даггеру, что необходимо создать объект и
    // инициализировать это поле. Такое поле(глобальная переменная, а не аргумент конструктора)
    // обязательно должно быть публичным, и наделено модификатором lateinit и
    // быть изменяемым var
    @Inject
    lateinit var getCocktailListUseCase: GetCocktailListUseCase

    // Чтобы даггер смог инжектировать(доставить) зависимости, ему нужен объект класса
    // куда он должен доставить зависимости. Это делатся при помощи ф-и inject,
    // которую мы написали в компоненте даггер (MainComponent)
    init {
        MainComponent.requireComponent().inject(this)
    }

    suspend fun getCocktailList(): List<Drink> {
        return getCocktailListUseCase.invoke()
    }
}

class MainViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel() as T
    }
}