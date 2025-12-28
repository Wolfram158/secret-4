package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidSeedException(value: String) :
    CommandLine.TypeConversionException("Invalid value of seed: $value")
