package com.example.main.data

import com.example.main.domain.User

interface GetUserListUseCase {
    operator fun invoke(): List<User>
}