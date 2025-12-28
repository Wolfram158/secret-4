package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.math.sin
import kotlin.random.Random

object Waves : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        dst.x = x + params.b * sin(y / (params.c * params.c))
        dst.y = y + params.e * sin(x / (params.f * params.f))
    }
}
