package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidCountOfThreadsException

object ThreadsTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidCountOfThreadsException(value)
    },
)
