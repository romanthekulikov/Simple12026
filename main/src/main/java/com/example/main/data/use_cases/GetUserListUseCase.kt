package com.example.main.data.use_cases

import com.example.main.domain.entities.User

interface GetUserListUseCase {
    operator fun invoke(): List<User>
}