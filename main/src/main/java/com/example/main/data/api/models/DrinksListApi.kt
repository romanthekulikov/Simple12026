package com.example.main.data.api.models

import com.example.main.domain.entities.DrinksList

data class DrinksListApi(
    override val drinks: List<DrinkApi>,
) : DrinksList
