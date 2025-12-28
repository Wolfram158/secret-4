package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

object Swirl : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val rSquare = Utils.squaredEuclideanRadius(x, y)
        val sinR2 = sin(rSquare)
        val cosR2 = cos(rSquare)
        dst.x = x * sinR2 - y * cosR2
        dst.y = x * cosR2 + y * sinR2
    }
}
