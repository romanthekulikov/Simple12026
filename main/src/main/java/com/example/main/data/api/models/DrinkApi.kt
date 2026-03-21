package com.example.main.data.api.models

import com.example.main.domain.entities.Drink
import com.google.gson.annotations.SerializedName

data class DrinkApi(
    @SerializedName("strDrink") override val name: String = "",
    @SerializedName("strDrinkThumb") override val imageUrl: String = "",
) : Drink