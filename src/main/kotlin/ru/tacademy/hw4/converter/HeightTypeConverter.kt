package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidHeightException

object HeightTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidHeightException(value)
    },
)
