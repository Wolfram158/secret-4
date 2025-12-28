package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidAffineParamsException(value: String) :
    CommandLine.TypeConversionException("Invalid affine params: $value")
