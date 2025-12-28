package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidSeedException

object SeedTypeConverter : IntTypeConverterWithRange(
    Int.MIN_VALUE,
    Int.MAX_VALUE,
    { value ->
        throw InvalidSeedException(value)
    },
)
