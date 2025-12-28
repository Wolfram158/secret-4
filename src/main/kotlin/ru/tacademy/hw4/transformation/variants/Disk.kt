package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.transformation.Utils
import kotlin.math.PI
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

object Disk : Transformer {
    override fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    ) {
        val theta = atan(x / y)
        val r = Utils.euclideanRadius(x, y)
        val thetaOverPI = theta / PI
        val rTimesPI = r * PI
        dst.x = thetaOverPI * sin(rTimesPI)
        dst.y = thetaOverPI * cos(rTimesPI)
    }
}
