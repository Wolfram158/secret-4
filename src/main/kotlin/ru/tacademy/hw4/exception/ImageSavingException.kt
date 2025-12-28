package ru.tacademy.hw4.exception

class ImageSavingException(value: String) :
    RuntimeException("Probably, error occurred when saving generated image to path: $value")
