package ru.tacademy.hw4.measurement

import kotlinx.coroutines.runBlocking
import ru.tacademy.hw4.AppModel
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.TransformationWithWeight
import ru.tacademy.hw4.transformation.variants.Cross
import ru.tacademy.hw4.transformation.variants.Exponential
import ru.tacademy.hw4.transformation.variants.Handkerchief
import ru.tacademy.hw4.transformation.variants.Spiral
import java.io.File
import kotlin.system.measureTimeMillis

object Measurement {
    private const val BASE_DIR = "./measurement"

    fun generateReport() = runBlocking {
        process("thread1.png", 1)
        process("thread2.png", 2)
        process("thread4.png", 4)
        process("thread8.png", 8)
        process("thread12.png", 12)
        process("thread16.png", 16)
    }

    fun generateReportWithLockFree() = runBlocking {
        process("thread1.png", 1, true)
        process("thread2.png", 2, true)
        process("thread4.png", 4, true)
        process("thread8.png", 8, true)
        process("thread12.png", 12, true)
        process("thread16.png", 16, true)
    }

    private suspend fun process(name: String, threads: Int, isLockFree: Boolean = false) {
        val config =
            Config().copy(
                threads = threads,
                outputPath = "$BASE_DIR/$name",
                iterationCount = 15000,
                functions = listOf(
                    TransformationWithWeight(
                        name = "Handkerchief",
                        transformer = Handkerchief,
                        weight = 0.8,
                    ),
                    TransformationWithWeight(
                        name = "Cross",
                        transformer = Cross,
                        weight = 0.5,
                    ),
                    TransformationWithWeight(
                        name = "Spiral",
                        transformer = Spiral,
                        weight = 0.3,
                    ),
                    TransformationWithWeight(
                        name = "Exponential",
                        transformer = Exponential,
                        weight = 0.2,
                    ),
                ),
                symmetryLevel = 3,
                isLockFree = isLockFree,
            )
        val time = measureTimeMillis {
            AppModel.generateAndSave(config)
        }
        val report = buildString {
            append("Size: ${config.size.width} x ${config.size.height}")
            appendLine()
            append("Time, ms: $time")
            appendLine()
            append("Threads: ${config.threads}")
            appendLine()
            append("Inner iterations count: ${config.iterationCount}")
            appendLine()
            append("Is lock free: ${config.isLockFree}")
        }
        File("$BASE_DIR/$name-report.txt").writeText(report)
    }
}
