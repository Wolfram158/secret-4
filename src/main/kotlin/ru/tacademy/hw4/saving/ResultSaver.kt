package ru.tacademy.hw4.saving

import ru.tacademy.hw4.entity.Pixel

interface ResultSaver {
    fun <T : Pixel> save(pixels: List<List<T>>, pathToOutput: String)
}
