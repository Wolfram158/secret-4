package ru.tacademy.hw4.generation

import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import ru.tacademy.hw4.di.AppComponent
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.entity.RGBTriple
import ru.tacademy.hw4.entity.SafePixel
import kotlin.math.PI
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

object CoroutineGenerator : Generator {
    override suspend fun generate(config: Config): List<List<SafePixel>> {
        val random = Random(config.seed)
        val pixels = Utils.getPixels(config.size.width, config.size.height) {
            SafePixel(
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

    private suspend fun generateStage1(
        pixels: List<MutableList<SafePixel>>,
        config: Config,
        random: Random,
    ) {
        val scope = AppComponent.provideDefaultScope(config.threads)
        val affines = AffineGenerator.generate(config.affineCount, random)
        val almostPerThread =
            ceil(Generator.OUTER_COUNT.toDouble() / config.threads).toInt()
        val delta = 2 * PI / config.symmetryLevel
        val sines = mutableListOf<Double>()
        val cosines = mutableListOf<Double>()
        for (j in 0..<config.symmetryLevel) {
            val phi = delta * j
            sines.add(sin(phi))
            cosines.add(cos(phi))
        }
        buildList {
            (0..<Generator.OUTER_COUNT)
                .windowed(almostPerThread, almostPerThread, true)
                .forEach { group ->
                    add(
                        scope.launch {
                            val dst = Coordinates(0.0, 0.0)
                            Utils.doSomeGenerationWorkSafe(
                                pixels,
                                affines,
                                sines,
                                cosines,
                                dst,
                                config,
                                group.size,
                                random,
                            )
                        },
                    )
                }
        }.joinAll()
    }
}
