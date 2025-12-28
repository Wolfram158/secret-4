package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.math.sin
import kotlin.random.Random

object Sinusoidal : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        dst.x = sin(x)
        dst.y = sin(y)
    }
}
