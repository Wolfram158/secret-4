package ru.tacademy.hw4.entity

class UnsafePixel(
    var hits: Long,
    var rgbColor: RGBTriple,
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
