package com.example.myapplication

import android.app.Application
import com.example.main.di.MainComponent

// Класс приложения, здесь мы инициализируем компоненты приложения, нуждающиеся в долгосрочной
// поставке контекста приложения. В рамках обучения инициализируем тут MainComponent даггера.
// Обязательно укажите этот класс в манифесте приложения через android:name=".MyApplication",
// иначе приложение не будет знать с чего начинать и создаст для него дефолтный объект класса
// Application, а не нащ.
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        MainComponent.init()
    }
}