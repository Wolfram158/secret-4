@file:Suppress("ktlint:standard:no-wildcard-imports")

package ru.tacademy.hw4.generation

import kotlinx.coroutines.sync.withLock
import ru.tacademy.hw4.entity.*
import kotlin.concurrent.atomics.AtomicReference
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.atomics.incrementAndFetch
import kotlin.math.log10
import kotlin.math.pow
import kotlin.random.Random

@OptIn(ExperimentalAtomicApi::class)
object Utils {
    inline fun <T : Pixel> getPixels(
        width: Int,
        height: Int,
        crossinline producer: () -> T,
    ): List<MutableList<T>> {
        return List(height) {
            MutableList(width) {
                producer()
            }
        }
    }

    fun <T : Pixel> processGammaCorrection(pixels: List<MutableList<T>>, gamma: Double) {
        var max = 0.0
        val normal = List(pixels.size) {
            MutableList(pixels[0].size) { 0.0 }
        }
        repeat(pixels.size) { y ->
            repeat(pixels[0].size) { x ->
                if (pixels[y][x].getHitsCount() != 0L) {
                    normal[y][x] = log10(pixels[y][x].getHitsCount().toDouble())
                    if (normal[y][x] > max) {
                        max = normal[y][x]
                    }
                }
            }
        }
        repeat(pixels.size) { y ->
            repeat(pixels[0].size) { x ->
                normal[y][x] /= max
                val red = (pixels[y][x].getRgbTriple().red * normal[y][x].pow(1 / gamma)).toInt()
                val green = (pixels[y][x].getRgbTriple().green * normal[y][x].pow(1 / gamma)).toInt()
                val blue = (pixels[y][x].getRgbTriple().blue * normal[y][x].pow(1 / gamma)).toInt()
                pixels[y][x].setRgbTriple(RGBTriple(red, green, blue))
            }
        }
    }

    suspend fun doSomeGenerationWorkSafe(
        pixels: List<MutableList<SafePixel>>,
        affines: List<AffineParams>,
        sines: List<Double>,
        cosines: List<Double>,
        dst: Coordinates,
        config: Config,
        groupSize: Int,
        random: Random,
    ) {
        var affine: AffineParams
        var x: Double
        var y: Double
        var transformationWithWeight: TransformationWithWeight
        var xAfterRotation: Double
        var yAfterRotation: Double
        var newX: Double
        var newY: Double
        var x1: Int
        var y1: Int
        repeat(groupSize) {
            newX = random.nextDouble(Generator.X_MIN, Generator.X_MAX)
            newY = random.nextDouble(Generator.Y_MIN, Generator.Y_MAX)
            for (i in Generator.MAGIC_NUMBER..<config.iterationCount) {
                affine = affines.random(random)
                x = affine.a * newX + affine.b * newY + affine.c
                y = affine.d * newX + affine.e * newY + affine.f
                transformationWithWeight = config.functions.random(random)
                transformationWithWeight.transformer.transform(x, y, affine, random, dst)
                newX = transformationWithWeight.weight * dst.x
                newY = transformationWithWeight.weight * dst.y
                if (i >= 0) {
                    for (j in 0..<config.symmetryLevel) {
                        xAfterRotation = newX * cosines[j] - newY * sines[j]
                        yAfterRotation = newX * sines[j] + newY * cosines[j]
                        if (xAfterRotation < Generator.X_MIN ||
                            yAfterRotation < Generator.Y_MIN ||
                            xAfterRotation > Generator.X_MAX ||
                            yAfterRotation > Generator.Y_MAX
                        ) {
                            continue
                        }
                        if (xAfterRotation in Generator.xRange && yAfterRotation in Generator.yRange) {
                            x1 =
                                config.size.width - (((Generator.X_MAX - xAfterRotation) / (Generator.X_MAX - Generator.X_MIN)) * config.size.width).toInt()
                            y1 =
                                config.size.height - (((Generator.Y_MAX - yAfterRotation) / (Generator.Y_MAX - Generator.Y_MIN)) * config.size.height).toInt()
                            if (x1 >= config.size.width || y1 >= config.size.height) {
                                continue
                            }
                            val color = pixels[y1][x1].rgbColor
                            var red: Int
                            var green: Int
                            var blue: Int
                            if (pixels[y1][x1].hits == 0L) {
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
                                pixels[y1][x1].mutex.withLock {
                                    pixels[y1][x1].rgbColor = newRgb
                                    pixels[y1][x1].hits++
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    fun doSomeGenerationWorkLockFree(
        pixels: List<MutableList<LockFreePixel>>,
        affines: List<AffineParams>,
        sines: List<Double>,
        cosines: List<Double>,
        dst: Coordinates,
        config: Config,
        groupSize: Int,
        random: Random,
    ) {
        var affine: AffineParams
        var x: Double
        var y: Double
        var transformationWithWeight: TransformationWithWeight
        var xAfterRotation: Double
        var yAfterRotation: Double
        var newX: Double
        var newY: Double
        var x1: Int
        var y1: Int
        repeat(groupSize) {
            newX = random.nextDouble(Generator.X_MIN, Generator.X_MAX)
            newY = random.nextDouble(Generator.Y_MIN, Generator.Y_MAX)
            for (i in Generator.MAGIC_NUMBER..<config.iterationCount) {
                affine = affines.random(random)
                x = affine.a * newX + affine.b * newY + affine.c
                y = affine.d * newX + affine.e * newY + affine.f
                transformationWithWeight = config.functions.random(random)
                transformationWithWeight.transformer.transform(x, y, affine, random, dst)
                newX = transformationWithWeight.weight * dst.x
                newY = transformationWithWeight.weight * dst.y
                if (i >= 0) {
                    for (j in 0..<config.symmetryLevel) {
                        xAfterRotation = newX * cosines[j] - newY * sines[j]
                        yAfterRotation = newX * sines[j] + newY * cosines[j]
                        if (xAfterRotation < Generator.X_MIN ||
                            yAfterRotation < Generator.Y_MIN ||
                            xAfterRotation > Generator.X_MAX ||
                            yAfterRotation > Generator.Y_MAX
                        ) {
                            continue
                        }
                        if (xAfterRotation in Generator.xRange && yAfterRotation in Generator.yRange) {
                            x1 =
                                config.size.width - (((Generator.X_MAX - xAfterRotation) / (Generator.X_MAX - Generator.X_MIN)) * config.size.width).toInt()
                            y1 =
                                config.size.height - (((Generator.Y_MAX - yAfterRotation) / (Generator.Y_MAX - Generator.Y_MIN)) * config.size.height).toInt()
                            if (x1 >= config.size.width || y1 >= config.size.height) {
                                continue
                            }
                            val dstTriple = RGBTriple(0, 0, 0)
                            updateRgbTripleLockFree(
                                pixels[y1][x1].rgbTripleRef,
                                pixels[y1][x1].hitsRef.load() == 0L,
                                dstTriple,
                                affine.color.red,
                                affine.color.green,
                                affine.color.blue,
                            )
                            pixels[y1][x1].hitsRef.incrementAndFetch()
                        }
                    }
                }
            }
        }
    }

    private fun updateRgbTripleLockFree(
        ref: AtomicReference<RGBTriple>,
        isZero: Boolean,
        dst: RGBTriple,
        red: Int,
        green: Int,
        blue: Int,
    ) {
        var isMissed = false
        while (true) {
            val triple = ref.load()
            if (isZero && !isMissed) {
                dst.red = red
                dst.green = green
                dst.blue = blue
            } else {
                dst.red = (triple.red + red) / 2
                dst.green = (triple.green + green) / 2
                dst.blue = (triple.blue + blue) / 2
            }
            if (ref.compareAndSet(triple, dst)) {
                break
            } else {
                isMissed = true
            }
        }
    }
}
