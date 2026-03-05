package com.example.main.data

import com.example.main.domain.User

data class UserImpl(
    override val id: Int,
    override val name: String,
) : User
