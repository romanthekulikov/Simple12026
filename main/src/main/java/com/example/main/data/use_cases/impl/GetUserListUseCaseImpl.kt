package com.example.main.data.use_cases.impl

import com.example.main.data.use_cases.GetUserListUseCase
import com.example.main.domain.entities.User
import com.example.main.domain.repositories.UserRepository
import javax.inject.Inject

// Чтобы даггер знал, что при создании объекта необходимо инжектировать
// в него(дать аргументы), используется аннотация @Inject накладываемая на конструктор класса.
// Приминение @Inject на конструктор класса возможно только когда создание объекта и
// необходимые для его создания аргументы описаны в модулях даггера
class GetUserListUseCaseImpl @Inject constructor(
    val repository: UserRepository,
) : GetUserListUseCase {

    override fun invoke(): List<User> = repository.getUserList()
}