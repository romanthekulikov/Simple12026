package com.example.main.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.main.databinding.ActivityMainBinding
import com.example.main.ui.adapters.UserAdapter

class MainActivity : AppCompatActivity(), UserAdapter.OnClickListener {
    private var binding: ActivityMainBinding? = null
    private var adapter: UserAdapter? = null
    private var mainViewModel: MainViewModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding?.root)

        mainViewModel = ViewModelProvider(this, MainViewModelFactory())[MainViewModel::class.java]

        val userList = mainViewModel?.getUserList() ?: emptyList()
        val layoutManager = LinearLayoutManager(this)
        val adapter = UserAdapter(userList.toMutableList(), this)
        this.adapter = adapter
        binding?.listUser?.layoutManager = layoutManager
        binding?.listUser?.adapter = adapter
    }

    override fun deleteUser(position: Int) {
        mainViewModel?.removeUser(position)
        adapter?.userList?.removeAt(position)
        adapter?.notifyItemRemoved(position)
    }
}