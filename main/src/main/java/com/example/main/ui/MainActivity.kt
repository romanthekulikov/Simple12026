package com.example.main.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.main.data.GetUserListUseCase
import com.example.main.data.GetUserListUseCaseImpl
import com.example.main.databinding.ActivityMainBinding
import com.example.main.ui.adapters.UserAdapter

class MainActivity : AppCompatActivity() {
    private var binding: ActivityMainBinding? = null
    val getUserListUseCase: GetUserListUseCase = GetUserListUseCaseImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding?.root)

        val userList = getUserListUseCase()
        val layoutManager = LinearLayoutManager(this)
        val adapter = UserAdapter(userList)
        binding?.listUser?.layoutManager = layoutManager
        binding?.listUser?.adapter = adapter
    }
}