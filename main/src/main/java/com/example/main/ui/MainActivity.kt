package com.example.main.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.main.databinding.ActivityMainBinding
import com.example.main.ui.adapters.CocktailAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private var binding: ActivityMainBinding? = null
    private var adapter: CocktailAdapter? = null
    private var mainViewModel: MainViewModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding?.root)

        mainViewModel = ViewModelProvider(this, MainViewModelFactory())[MainViewModel::class.java]

        val layoutManager = LinearLayoutManager(this)

        CoroutineScope(Dispatchers.IO).launch {
            val adapter = CocktailAdapter(mainViewModel?.getCocktailList() ?: emptyList())
            withContext(Dispatchers.Main) {
                this@MainActivity.adapter = adapter
                binding?.listUser?.layoutManager = layoutManager
                binding?.listUser?.adapter = adapter
            }
        }

    }
}