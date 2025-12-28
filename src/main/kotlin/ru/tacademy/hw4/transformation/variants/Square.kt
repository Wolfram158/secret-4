package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.random.Random

object Square : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        dst.x = random.nextDouble(0.0, 1.0) - 0.5
        dst.y = random.nextDouble(0.0, 1.0) - 0.5
    }
}
