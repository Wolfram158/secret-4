package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.math.PI
import kotlin.math.atan
import kotlin.random.Random

object Polar : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        dst.x = atan(x / y) / PI
        dst.y = Utils.euclideanRadius(x, y) - 1
    }
}
