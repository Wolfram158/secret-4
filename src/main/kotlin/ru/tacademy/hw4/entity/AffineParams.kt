package ru.tacademy.hw4.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlin.random.Random

@Serializable
data class AffineParams(
    @SerialName("a") val a: Double,
    @SerialName("b") val b: Double,
    @SerialName("c") val c: Double,
    @SerialName("d") val d: Double,
    @SerialName("e") val e: Double,
    @SerialName("f") val f: Double,
    @Transient val color: RGBTriple = RGBTriple(
        Random.nextInt(0, 256),
        Random.nextInt(0, 256),
        Random.nextInt(0, 256),
    ),
)
