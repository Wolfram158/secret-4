package ru.tacademy.hw4.converter

import ru.tacademy.hw4.exception.InvalidCountOfAffineTransformationsException

object AffineTransformCountTypeConverter : IntTypeConverterWithRange(
    1,
    Int.MAX_VALUE,
    { value ->
        throw InvalidCountOfAffineTransformationsException(value)
    },
)
