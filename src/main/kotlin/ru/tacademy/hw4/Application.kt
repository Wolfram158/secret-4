@file:Suppress("ktlint:standard:no-wildcard-imports")

package ru.tacademy.hw4

import kotlinx.coroutines.runBlocking
import picocli.CommandLine
import picocli.CommandLine.Command
import picocli.CommandLine.Option
import ru.tacademy.hw4.converter.*
import ru.tacademy.hw4.di.AppComponent
import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Size
import ru.tacademy.hw4.entity.TransformationWithWeight
import ru.tacademy.hw4.exception.ConfigReadingException
import java.lang.Double
import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.system.exitProcess
import kotlin.system.measureTimeMillis

@Command
class Application : Runnable {
    @Option(
        names = ["-w", "--width"],
        description = ["Width of image"],
        converter = [WidthTypeConverter::class],
        required = false,
    )
    private lateinit var width: Integer

    @Option(
        names = ["-h", "--height"],
        description = ["Height of image"],
        converter = [HeightTypeConverter::class],
        required = false,
    )
    private lateinit var height: Integer

    @Option(
        names = ["--seed"],
        description = ["Seed of random module"],
        converter = [SeedTypeConverter::class],
        required = false,
    )
    private lateinit var seed: Integer

    @Option(
        names = ["-o", "--output-path"],
        description = ["Path to output image"],
        required = false,
    )
    private lateinit var outputPath: String

    @Option(
        names = ["-c", "--config"],
        description = ["Path to configuration file (in json format)"],
        required = false,
    )
    private lateinit var configPath: String

    @Option(
        names = ["-t", "--threads"],
        description = ["Count of threads used to generate image"],
        converter = [ThreadsTypeConverter::class],
        required = false,
    )
    private lateinit var threadsCount: Integer

    @Option(
        names = ["-i", "--iteration-count"],
        description = ["Count of iterations used to generate image"],
        converter = [IterationsTypeConverter::class],
        required = false,
    )
    private lateinit var iterationCount: Integer

    @Option(
        names = ["-f", "--functions"],
        description = ["Functions used to generate image"],
        converter = [FunctionsTypeConverter::class],
        required = false,
    )
    private lateinit var functions: List<TransformationWithWeight>

    @Option(
        names = ["-ap", "--affine-params"],
        description = ["Affine params used to generate image in format: <a>,<b>,<c>,<d>,<e>,<f>"],
        converter = [AffineParamsTypeConverter::class],
        required = false,
    )
    private lateinit var affineParams: AffineParams

    @Option(
        names = ["--help"],
        description = ["Display help"],
        usageHelp = true,
        required = false,
    )
    private var help: Boolean = false

    @Option(
        names = ["-ac", "--affine-count"],
        description = ["Count of different affine transforms used to generate image"],
        converter = [AffineTransformCountTypeConverter::class],
        required = false,
    )
    private lateinit var affineCount: Integer

    @Option(
        names = ["--enable-gamma"],
        description = ["Enable gamma correction"],
        required = false,
    )
    private lateinit var isGammaEnabled: java.lang.Boolean

    @Option(
        names = ["-g", "--gamma"],
        description = ["Value of gamma correction coefficient"],
        converter = [GammaTypeConverter::class],
        required = false,
    )
    private lateinit var gamma: Double

    @Option(
        names = ["-s", "--symmetry-level"],
        description = ["Value of symmetry-level"],
        converter = [SymmetryLevelTypeConverter::class],
        required = false,
    )
    private lateinit var symmetryLevel: Integer

    @Option(
        names = ["--lock-free"],
        description = ["Is lock free algorithm used in case of multithreading"],
        required = false,
    )
    private lateinit var isLockFree: java.lang.Boolean

    override fun run() {
        runBlocking {
            AppModel.generateAndSave(getConfig())
        }
    }

    private fun getConfig(): Config {
        val config = try {
            if (::configPath.isInitialized) {
                AppComponent.json.decodeFromString<Config>(Path(configPath).readText())
            } else {
                Config()
            }
        } catch (e: Exception) {
            throw ConfigReadingException(configPath, e.message.toString())
        }

        if (!::width.isInitialized) {
            width = config.size.width as Integer
        }

        if (!::height.isInitialized) {
            height = config.size.height as Integer
        }

        if (!::seed.isInitialized) {
            seed = config.size.width as Integer
        }

        if (!::outputPath.isInitialized) {
            outputPath = config.outputPath
        }

        if (!::threadsCount.isInitialized) {
            threadsCount = config.threads as Integer
        }

        if (!::iterationCount.isInitialized) {
            iterationCount = config.iterationCount as Integer
        }

        if (!::affineParams.isInitialized) {
            affineParams = config.affineParams
        }

        if (!::functions.isInitialized) {
            functions = config.functions
        }

        if (!::affineCount.isInitialized) {
            affineCount = config.affineCount as Integer
        }

        if (!::isGammaEnabled.isInitialized) {
            isGammaEnabled = config.isGammaEnabled as java.lang.Boolean
        }

        if (!::gamma.isInitialized) {
            gamma = config.gamma as Double
        }

        if (!::symmetryLevel.isInitialized) {
            symmetryLevel = config.symmetryLevel as Integer
        }

        if (!::isLockFree.isInitialized) {
            isLockFree = config.isLockFree as java.lang.Boolean
        }

        return Config(
            size = Size(
                width = width.toInt(),
                height = height.toInt(),
            ),
            iterationCount = iterationCount.toInt(),
            outputPath = outputPath,
            threads = threadsCount.toInt(),
            seed = seed.toInt(),
            affineParams = affineParams,
            functions = functions,
            affineCount = affineCount.toInt(),
            gamma = gamma.toDouble(),
            isGammaEnabled = java.lang.Boolean.parseBoolean(isGammaEnabled.toString()),
            symmetryLevel = symmetryLevel.toInt(),
            isLockFree = isLockFree.booleanValue(),
        )
    }
}

fun main(args: Array<String>) {
    var exitCode: Int
    val time = measureTimeMillis {
        exitCode = CommandLine(Application()).execute(*args)
    }
    println("Time taken, ms: $time")
    exitProcess(exitCode)
}
