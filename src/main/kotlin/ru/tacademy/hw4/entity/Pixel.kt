package ru.tacademy.hw4.entity

interface Pixel {
    fun getRgbTriple(): RGBTriple

    fun getHitsCount(): Long

    fun setRgbTriple(rgbTriple: RGBTriple)
}
