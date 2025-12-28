package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.random.Random

object Spherical : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val rSquare = Utils.squaredEuclideanRadius(x, y)
        dst.x = x / rSquare
        dst.y = y / rSquare
    }
}
