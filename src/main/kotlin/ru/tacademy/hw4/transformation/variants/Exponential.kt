package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import kotlin.math.E
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.random.Random

object Exponential : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val yTimesPI = y * PI
        val xExp = E.pow(x - 1)
        dst.x = xExp * cos(yTimesPI)
        dst.y = xExp * sin(yTimesPI)
    }
}
