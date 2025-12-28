package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidFunctionsException(value: String) :
    CommandLine.TypeConversionException("Invalid function:weight pair: $value")
