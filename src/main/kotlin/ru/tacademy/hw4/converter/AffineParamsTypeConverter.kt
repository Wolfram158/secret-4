package ru.tacademy.hw4.converter

import picocli.CommandLine
import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.exception.InvalidAffineParamsException

object AffineParamsTypeConverter : CommandLine.ITypeConverter<AffineParams> {
    override fun convert(value: String): AffineParams {
        val parts = value.split(",")
        if (parts.size != 6) {
            throw InvalidAffineParamsException(value)
        }
        return try {
            parts
                .map { it.toDouble() }
                .run {
                    AffineParams(
                        a = get(0),
                        b = get(1),
                        c = get(2),
                        d = get(3),
                        e = get(4),
                        f = get(5),
                    )
                }
        } catch (_: NumberFormatException) {
            throw InvalidAffineParamsException(value)
        }
    }
}
