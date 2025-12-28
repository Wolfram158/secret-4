package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidSymmetryLevelException(value: String) :
    CommandLine.TypeConversionException("Invalid value of symmetry level: $value")
