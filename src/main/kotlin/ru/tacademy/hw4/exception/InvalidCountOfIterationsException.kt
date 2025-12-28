package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidCountOfIterationsException(value: String) :
    CommandLine.TypeConversionException("Invalid count of iterations: $value")
