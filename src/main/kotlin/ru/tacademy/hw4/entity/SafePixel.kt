package ru.tacademy.hw4.entity

import kotlinx.coroutines.sync.Mutex

class SafePixel(
    var hits: Long,
    var rgbColor: RGBTriple,
    val mutex: Mutex = Mutex(),
) : Pixel {
    override fun getRgbTriple(): RGBTriple {
        return rgbColor
    }

    override fun getHitsCount(): Long {
        return hits
    }

    override fun setRgbTriple(rgbTriple: RGBTriple) {
        rgbColor = rgbTriple
    }
}
