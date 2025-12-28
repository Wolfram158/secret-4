package ru.tacademy.hw4.saving

import ru.tacademy.hw4.entity.Pixel
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

object ImageSaver : ResultSaver {
    override fun <T : Pixel> save(pixels: List<List<T>>, pathToOutput: String) {
        if (pixels.isEmpty()) {
            return
        }

        val image = BufferedImage(pixels[0].size, pixels.size, BufferedImage.TYPE_INT_RGB)

        repeat(pixels.size) { y ->
            repeat(pixels[0].size) { x ->
                val triple = pixels[y][x].getRgbTriple()
                image.setRGB(
                    x,
                    y,
                    (triple.red shl 16) or (triple.green shl 8) or triple.blue,
                )
            }
        }

        ImageIO.write(image, "png", File(pathToOutput))
    }
}
