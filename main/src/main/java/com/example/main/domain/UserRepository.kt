package com.example.main.domain

interface UserRepository {
    fun getUserList(): List<User>
}