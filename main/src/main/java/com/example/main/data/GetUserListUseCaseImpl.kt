package com.example.main.data

import com.example.main.domain.User
import com.example.main.domain.UserRepository

class GetUserListUseCaseImpl : GetUserListUseCase {
    private val repository: UserRepository = UserRepositoryImpl()
    override fun invoke(): List<User> = repository.getUserList()
}