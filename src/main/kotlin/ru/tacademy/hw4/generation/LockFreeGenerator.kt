package ru.tacademy.hw4.generation

import ru.tacademy.hw4.di.AppComponent
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.entity.LockFreePixel
import ru.tacademy.hw4.entity.RGBTriple
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.AtomicReference
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.math.PI
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@OptIn(ExperimentalAtomicApi::class)
object LockFreeGenerator : Generator {
    override suspend fun generate(config: Config): List<List<LockFreePixel>> {
        val random = Random(config.seed)
        val pixels = Utils.getPixels(config.size.width, config.size.height) {
            LockFreePixel(
                hitsRef = AtomicLong(0),
                rgbTripleRef = AtomicReference(
                    RGBTriple(
                        red = random.nextInt(0, 256),
                        green = random.nextInt(0, 256),
                        blue = random.nextInt(0, 256),
                    ),
                ),
            )
        }
        generateStage1(pixels, config, random)
        if (config.isGammaEnabled) {
            Utils.processGammaCorrection(pixels, config.gamma)
        }
        return pixels
    }

    private fun generateStage1(pixels: List<MutableList<LockFreePixel>>, config: Config, random: Random) {
        val affines = AffineGenerator.generate(config.affineCount, random)
        val delta = 2 * PI / config.symmetryLevel
        val sines = mutableListOf<Double>()
        val cosines = mutableListOf<Double>()
        for (j in 0..<config.symmetryLevel) {
            val phi = delta * j
            sines.add(sin(phi))
            cosines.add(cos(phi))
        }
        val executor = AppComponent.provideFixedThreadPoolExecutor(config.threads)
        val almostPerThread =
            ceil(Generator.OUTER_COUNT.toDouble() / config.threads).toInt()
        val countDownLatch = CountDownLatch(config.threads)
        (0..<Generator.OUTER_COUNT)
            .windowed(almostPerThread, almostPerThread, true)
            .forEach { group ->
                executor.execute {
                    val dst = Coordinates(0.0, 0.0)
                    Utils.doSomeGenerationWorkLockFree(
                        pixels = pixels,
                        affines = affines,
                        sines = sines,
                        cosines = cosines,
                        dst = dst,
                        config = config,
                        groupSize = group.size,
                        random = random,
                    )
                    countDownLatch.countDown()
                }
            }
        countDownLatch.await()
        executor.shutdown()
    }
}
