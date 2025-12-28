package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidHeightException(value: String) :
    CommandLine.TypeConversionException("Invalid value of height: $value")
