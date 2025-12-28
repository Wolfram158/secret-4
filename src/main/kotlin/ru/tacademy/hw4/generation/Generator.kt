package ru.tacademy.hw4.generation

import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Pixel

interface Generator {
    suspend fun generate(config: Config): List<List<Pixel>>

    companion object {
        const val X_MIN = -1.777
        const val X_MAX = 1.777
        const val Y_MIN = -1.0
        const val Y_MAX = 1.0
        val xRange = X_MIN..X_MAX
        val yRange = Y_MIN..Y_MAX
        const val MAGIC_NUMBER = -20
        const val OUTER_COUNT = 10000
    }
}
