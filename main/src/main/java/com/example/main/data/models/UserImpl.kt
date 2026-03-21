package com.example.main.data.models

import com.example.main.domain.entities.User

data class UserImpl(
    override val id: Int,
    override val name: String,
) : User