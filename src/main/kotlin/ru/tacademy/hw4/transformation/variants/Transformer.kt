package ru.tacademy.hw4.transformation.variants

import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.exception.TransformationNotSupportedException
import kotlin.random.Random

sealed interface Transformer {
    fun transform(
        x: Double,
        y: Double,
        params: AffineParams,
        random: Random,
        dst: Coordinates,
    )

    companion object {
        val subclasses = Transformer::class.sealedSubclasses

        fun fromString(string: String): Transformer {
            return subclasses
                .find { kclass ->
                    kclass
                        .simpleName
                        ?.lowercase()
                        ?.trim() == string.lowercase().trim()
                }
                ?.objectInstance
                ?: throw TransformationNotSupportedException(
                    string,
                )
        }
    }
}
