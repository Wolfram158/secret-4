package ru.tacademy.hw4.exception

class InvalidGammaException(value: String) :
    RuntimeException("Invalid value of gamma correction coefficient: $value. Must be greater than 1.")
