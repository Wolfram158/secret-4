package ru.tacademy.hw4.generation

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.RGBTriple
import kotlin.math.pow
import kotlin.random.Random

object AffineGenerator {
    private const val MIN_1 = -1.5
    private const val MIN_2 = -1.0
    private const val MAX_1 = 1.5
    private const val MAX_2 = 1.0

    fun areParamsValid(
        a: Double,
        b: Double,
        d: Double,
        e: Double,
    ): Boolean {
        val aSqPlusDSq = a * a + d * d
        val bSqPlusESq = b * b + e * e
        return aSqPlusDSq < 1 && bSqPlusESq < 1 && aSqPlusDSq + bSqPlusESq < 1 + (a * e - b * d).pow(
            2,
        )
    }

    fun generate(affineCount: Int, random: Random): List<AffineParams> {
        val limit = 256
        return buildList {
            var a: Double
            var b: Double
            var d: Double
            var e: Double
            repeat(affineCount) {
                do {
                    a = random.nextDouble(MIN_2, MAX_2)
                    b = random.nextDouble(MIN_2, MAX_2)
                    d = random.nextDouble(MIN_2, MAX_2)
                    e = random.nextDouble(MIN_2, MAX_2)
                } while (!areParamsValid(a, b, d, e))

                val c = random.nextDouble(MIN_1, MAX_1)
                val f = random.nextDouble(MIN_1, MAX_1)
                add(
                    AffineParams(
                        a,
                        b,
                        c,
                        d,
                        e,
                        f,
                        RGBTriple(
                            random.nextInt(0, limit),
                            random.nextInt(0, limit),
                            random.nextInt(0, limit),
                        ),
                    ),
                )
            }
        }
    }
}
