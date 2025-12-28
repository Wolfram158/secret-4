package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidGammaException

object GammaTypeConverter : DoubleTypeConverterWithRange(
    1.0,
    Double.MAX_VALUE,
    { value ->
        throw InvalidGammaException(value)
    },
)
