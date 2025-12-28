package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.random.Random

object Horseshoe : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val r = Utils.euclideanRadius(x, y)
        val newX = x * x - y * y
        val newY = 2 * x * y
        dst.x = newX / r
        dst.y = newY / r
    }
}
