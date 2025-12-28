package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidWidthException(value: String) :
    CommandLine.TypeConversionException("Invalid value of width: $value")
