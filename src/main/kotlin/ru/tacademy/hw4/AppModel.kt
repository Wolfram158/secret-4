package ru.tacademy.hw4

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.tacademy.hw4.entity.Config
import ru.tacademy.hw4.exception.ImageSavingException
import ru.tacademy.hw4.generation.CoroutineGenerator
import ru.tacademy.hw4.generation.LockFreeGenerator
import ru.tacademy.hw4.generation.SequentialGenerator
import ru.tacademy.hw4.saving.ImageSaver

object AppModel {
    suspend fun generateAndSave(config: Config) {
        val generator = if (config.threads == 1) {
            SequentialGenerator
        } else if (!config.isLockFree) {
            CoroutineGenerator
        } else {
            LockFreeGenerator
        }
        val saver = ImageSaver
        val generated = generator.generate(config)
        withContext(Dispatchers.IO) {
            try {
                saver.save(generated, config.outputPath)
            } catch (_: Exception) {
                throw ImageSavingException(config.outputPath)
            }
        }
    }
}
