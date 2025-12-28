package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.random.Random

object Cross : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val crossR = x * x - y * y
        dst.x = x / crossR
        dst.y = y / crossR
    }
}
