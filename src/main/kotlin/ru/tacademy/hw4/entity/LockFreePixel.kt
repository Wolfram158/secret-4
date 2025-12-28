package ru.tacademy.hw4.entity

import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.AtomicReference
import kotlin.concurrent.atomics.ExperimentalAtomicApi

@OptIn(ExperimentalAtomicApi::class)
class LockFreePixel(
    val hitsRef: AtomicLong,
    val rgbTripleRef: AtomicReference<RGBTriple>,
) : Pixel {
    override fun getRgbTriple(): RGBTriple {
        return rgbTripleRef.load()
    }

    override fun getHitsCount(): Long {
        return hitsRef.load()
    }

    override fun setRgbTriple(rgbTriple: RGBTriple) {
        rgbTripleRef.store(rgbTriple)
    }
}
