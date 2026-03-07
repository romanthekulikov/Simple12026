package com.example.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.main.data.GetUserListUseCase
import com.example.main.data.GetUserListUseCaseImpl
import com.example.main.domain.User

class MainViewModel : ViewModel() {
    private val getUserListUseCase: GetUserListUseCase = GetUserListUseCaseImpl()
    private var userList = listOf<User>()
    private var listChanged = false

    fun getUserList(): List<User> {
        if (!listChanged) {
            reloadUserList()
        }
        return userList
    }

    fun removeUser(userPosition: Int) {
        listChanged = true
        userList = userList.minus(userList[userPosition])
    }

    fun reloadUserList() {
        userList = getUserListUseCase()
        listChanged = false
    }
}

class MainViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel() as T
    }
}