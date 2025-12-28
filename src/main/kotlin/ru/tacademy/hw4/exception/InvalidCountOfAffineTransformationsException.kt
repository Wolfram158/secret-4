package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidCountOfAffineTransformationsException(value: String) :
    CommandLine.TypeConversionException("Invalid count of affine transformations: $value")
