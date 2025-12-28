package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidWidthException

object WidthTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidWidthException(value)
    },
)
