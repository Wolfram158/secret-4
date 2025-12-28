package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidCountOfIterationsException

object IterationsTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidCountOfIterationsException(value)
    },
)
