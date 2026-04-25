package com.example.main.di

import com.example.main.di.modules.ApiModule
import com.example.main.di.modules.RepositoryModule
import com.example.main.di.modules.UseCaseModule
import com.example.main.ui.MainViewModel
import dagger.Component
import javax.inject.Singleton

// Это основной компонент даггера для main фиче-модуля, применяется аннотация @Component,
// здесь указываются модули, необходимые этому компоненту для создания инжектируемых объектов.

// Аннотация @Singleton подсказывает даггеру, что внутри модулей есть объект, который
// не нужно пересоздавать при каждой попытке его получить, а отдать уже созданный.
@Component(modules = [UseCaseModule::class, ApiModule::class, RepositoryModule::class])
@Singleton
interface MainComponent {

    // Ф-я inject будет использоваться компонентами приложения, для которых
    // необходима поставка зависимостей(объектов). В аргументы такой ф-и кладется
    // обхект компонента, которому нужны зависимости.
    fun inject(mainViewModel: MainViewModel)

    companion object {
        private var instance: MainComponent? = null

        fun init(): MainComponent {
            if (instance == null) {
                // Создание компонента даггера возможно только после компиляции проекта,
                // так как Dagger 2 на основе аннотаций генерирует код,
                // в данном случае DaggerMainComponent: объекты компонентов Dagger 2,
                // имеют название Dagger<имя вашего компонента>.
                instance = DaggerMainComponent.builder().build()
            }

            return requireComponent()
        }

        fun requireComponent(): MainComponent {
            return instance ?: throw IllegalStateException("Main component not initialized")
        }
    }
}