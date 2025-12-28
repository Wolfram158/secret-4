package ru.tacademy.hw4.exception

class ConfigReadingException(fileName: String, originMessage: String) :
    RuntimeException("Error occurred when reading config file: $fileName\n$originMessage")
