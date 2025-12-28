package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

object Diamond : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val theta = atan(x / y)
        val r = Utils.euclideanRadius(x, y)
        dst.x = sin(theta) * cos(r)
        dst.y = cos(theta) * sin(r)
    }
}
