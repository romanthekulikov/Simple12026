package com.example.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.main.data.use_cases.GetCocktailListUseCase
import com.example.main.data.use_cases.impl.GetCocktailListUseCaseImpl
import com.example.main.domain.entities.Drink

class MainViewModel : ViewModel() {
    private val getCocktailListUseCase: GetCocktailListUseCase = GetCocktailListUseCaseImpl()

    suspend fun getCocktailList(): List<Drink> {
        return getCocktailListUseCase()
    }
}

class MainViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel() as T
    }
}