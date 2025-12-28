package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidSymmetryLevelException

object SymmetryLevelTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidSymmetryLevelException(value)
    },
)
