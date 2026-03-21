package com.example.main.domain.repositories

import com.example.main.domain.entities.User

interface UserRepository {
    fun getUserList(): List<User>
}