package ru.tacademy.hw4.exception

class TransformationNotSupportedException(value: String) :
    RuntimeException("Transformer is not supported: $value")
