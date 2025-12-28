package ru.tacademy.hw4

import kotlinx.coroutines.test.runTest
import picocli.CommandLine
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.entity.Size
import ru.tacademy.hw4.exception.ApplicationExceptionHandler
import java.io.File
import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ApplicationTest {
    private val randName
        get() = "${Random.nextInt()}${Random.nextInt()}${Random.nextInt()}.png"

    private suspend fun base(threads: Int) {
        val name = randName
        try {
            val config =
                Config().copy(
                    threads = threads,
                    outputPath = name,
                    size = Size(
                        width = 100,
                        height = 100,
                    ),
                )
            AppModel.generateAndSave(config)
            assertTrue {
                File(config.outputPath).exists()
            }
        } finally {
            Files.deleteIfExists(Path(name))
        }
    }

    @Test
    fun singleThreadCaseTest() = runTest {
        base(1)
    }

    @Test
    fun multipleThreadsCaseTest() = runTest {
        base(16)
    }

    @Test
    fun commonTest() {
        val name = randName
        try {
            assertEquals(
                0,
                CommandLine(Application())
                    .setExecutionExceptionHandler(ApplicationExceptionHandler)
                    .execute(*arrayOf("-c=tests/test_config.json", "-o=$name")),
            )
        } finally {
            Files.deleteIfExists(Path(name))
        }
    }
}
