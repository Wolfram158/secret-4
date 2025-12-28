package ru.tacademy.hw4.generation

import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.entity.RGBTriple
import ru.tacademy.hw4.entity.UnsafePixel
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

object SequentialGenerator : Generator {
    override suspend fun generate(config: Config): List<List<UnsafePixel>> {
        val random = Random(config.seed)
        val pixels = Utils.getPixels(config.size.width, config.size.height) {
            UnsafePixel(
                hits = 0,
                rgbColor = RGBTriple(
                    red = random.nextInt(0, 256),
                    green = random.nextInt(0, 256),
                    blue = random.nextInt(0, 256),
                ),
            )
        }
        generateStage1(pixels, config, random)
        if (config.isGammaEnabled) {
            Utils.processGammaCorrection(pixels, config.gamma)
        }
        return pixels
    }

    private fun generateStage1(pixels: List<MutableList<UnsafePixel>>, config: Config, random: Random) {
        val affines = AffineGenerator.generate(config.affineCount, random)
        val xMin = -1.777
        val xMax = 1.777
        val yMin = -1.0
        val yMax = 1.0
        val magicNumber = -20
        val outerCount = 10000
        val dst = Coordinates(0.0, 0.0)
        val delta = 2 * PI / config.symmetryLevel
        val sines = mutableListOf<Double>()
        val cosines = mutableListOf<Double>()
        for (j in 0..<config.symmetryLevel) {
            val phi = delta * j
            sines.add(sin(phi))
            cosines.add(cos(phi))
        }
        repeat(outerCount) {
            var newX = random.nextDouble(xMin, xMax)
            var newY = random.nextDouble(yMin, yMax)
            for (i in magicNumber..<config.iterationCount) {
                val affine = affines.random()
                val x = affine.a * newX + affine.b * newY + affine.c
                val y = affine.d * newX + affine.e * newY + affine.f
                val transformationWithWeight = config.functions.random()
                transformationWithWeight.transformer.transform(x, y, affine, random, dst)
                newX = transformationWithWeight.weight * dst.x
                newY = transformationWithWeight.weight * dst.y
                if (i >= 0) {
                    for (j in 0..<config.symmetryLevel) {
                        val xAfterRotation = newX * cosines[j] - newY * sines[j]
                        val yAfterRotation = newX * sines[j] + newY * cosines[j]
                        if (xAfterRotation < Generator.X_MIN ||
                            yAfterRotation < Generator.Y_MIN ||
                            xAfterRotation > Generator.X_MAX ||
                            yAfterRotation > Generator.Y_MAX
                        ) {
                            continue
                        }
                        if (xAfterRotation in Generator.xRange && yAfterRotation in Generator.yRange) {
                            val x1 =
                                config.size.width - (((Generator.X_MAX - xAfterRotation) / (Generator.X_MAX - Generator.X_MIN)) * config.size.width).toInt()
                            val y1 =
                                config.size.height - (((Generator.Y_MAX - yAfterRotation) / (Generator.Y_MAX - Generator.Y_MIN)) * config.size.height).toInt()
                            if (x1 < config.size.width && y1 < config.size.height) {
                                val color = pixels[y1][x1].rgbColor
                                var red: Int
                                var green: Int
                                var blue: Int
                                if (pixels[y1][x1].getHitsCount() == 0L) {
                                    red = affine.color.red
                                    green = affine.color.green
                                    blue = affine.color.blue
                                } else {
                                    red = (color.red + affine.color.red) / 2
                                    green = (color.green + affine.color.green) / 2
                                    blue = (color.blue + affine.color.blue) / 2
                                }
                                val newRgb = RGBTriple(red, green, blue)
                                if (x1 < config.size.width && y1 < config.size.height) {
                                    pixels[y1][x1].rgbColor = newRgb
                                    pixels[y1][x1].hits++
                                }
                                pixels[y1][x1].hits++
                            }
                        }
                    }
                }
            }
        }
    }
}
