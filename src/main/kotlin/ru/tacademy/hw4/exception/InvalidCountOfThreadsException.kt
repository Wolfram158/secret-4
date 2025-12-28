package ru.tacademy.hw4.exception

import picocli.CommandLine

class InvalidCountOfThreadsException(value: String) :
    CommandLine.TypeConversionException("Invalid count of threads: $value")
