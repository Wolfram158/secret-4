package ru.tacademy.hw4.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.serialization.json.Json
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

object AppComponent {
    val json by lazy {
        Json {
            prettyPrint = true
            explicitNulls = false
        }
    }

    fun provideDefaultScope(limit: Int) =
        CoroutineScope(Dispatchers.Default.limitedParallelism(limit) + SupervisorJob())

    fun provideFixedThreadPoolExecutor(limit: Int): ExecutorService = Executors.newFixedThreadPool(limit)
}
