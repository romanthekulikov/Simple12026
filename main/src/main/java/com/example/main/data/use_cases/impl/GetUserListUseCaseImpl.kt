package com.example.main.data.use_cases.impl

import com.example.main.data.repositories.UserRepositoryImpl
import com.example.main.data.use_cases.GetUserListUseCase
import com.example.main.domain.entities.User
import com.example.main.domain.repositories.UserRepository

class GetUserListUseCaseImpl : GetUserListUseCase {
    private val repository: UserRepository = UserRepositoryImpl()
    override fun invoke(): List<User> = repository.getUserList()
}