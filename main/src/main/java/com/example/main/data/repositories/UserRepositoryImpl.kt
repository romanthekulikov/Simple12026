package com.example.main.data.repositories

import com.example.main.data.models.UserImpl
import com.example.main.domain.entities.User
import com.example.main.domain.repositories.UserRepository

class UserRepositoryImpl : UserRepository {
    override fun getUserList(): List<User> = listOf(
        UserImpl(0, " User 0"),
        UserImpl(1, " User 1"),
        UserImpl(2, " User 2"),
        UserImpl(3, " User 3"),
    )
}