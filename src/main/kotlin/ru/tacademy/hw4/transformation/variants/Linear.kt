package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.random.Random

object Linear : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        dst.x = x
        dst.y = y
    }
}
