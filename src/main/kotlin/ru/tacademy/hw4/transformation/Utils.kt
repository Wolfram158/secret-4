package ru.tacademy.hw4.transformation

import kotlin.math.sqrt

object Utils {
    fun euclideanRadius(x: Double, y: Double): Double {
        return sqrt(x * x + y * y)
    }

    fun squaredEuclideanRadius(x: Double, y: Double): Double {
        return x * x + y * y
    }
}
