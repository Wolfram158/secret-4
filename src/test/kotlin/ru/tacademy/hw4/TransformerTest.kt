package ru.tacademy.hw4

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import ru.tacademy.hw4.entity.AffineParams
import ru.tacademy.hw4.entity.Coordinates
import ru.tacademy.hw4.entity.RGBTriple
import ru.tacademy.hw4.transformation.variants.Cross
import ru.tacademy.hw4.transformation.variants.Diamond
import ru.tacademy.hw4.transformation.variants.Disk
import ru.tacademy.hw4.transformation.variants.Exponential
import ru.tacademy.hw4.transformation.variants.Handkerchief
import ru.tacademy.hw4.transformation.variants.Heart
import ru.tacademy.hw4.transformation.variants.Horseshoe
import ru.tacademy.hw4.transformation.variants.Hyperbolic
import ru.tacademy.hw4.transformation.variants.Linear
import ru.tacademy.hw4.transformation.variants.Polar
import ru.tacademy.hw4.transformation.variants.Sinusoidal
import ru.tacademy.hw4.transformation.variants.Spherical
import ru.tacademy.hw4.transformation.variants.Spiral
import ru.tacademy.hw4.transformation.variants.Square
import ru.tacademy.hw4.transformation.variants.Swirl
import ru.tacademy.hw4.transformation.variants.Waves
import kotlin.math.E
import kotlin.math.PI
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.random.Random
import kotlin.test.assertTrue

class TransformerTest {
    @Test
    fun crossTest() {
        val x = 10.0
        val y = 8.0
        val f = 1 / (x * x - y * y)
        val transformer = Cross
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(f * x, dst.x) },
            { assertEquals(f * y, dst.y) },
        )
    }

    @Test
    fun diamondTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Diamond
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(theta) * cos(r), dst.x) },
            { assertEquals(cos(theta) * sin(r), dst.y) },
        )
    }

    @Test
    fun diskTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val c = theta / PI
        val phi = PI * r
        val transformer = Disk
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(phi) * c, dst.x) },
            { assertEquals(cos(phi) * c, dst.y) },
        )
    }

    @Test
    fun exponentialTest() {
        val x = 10.0
        val y = 8.0
        val c = E.pow(x - 1)
        val phi = PI * y
        val transformer = Exponential
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(cos(phi) * c, dst.x) },
            { assertEquals(sin(phi) * c, dst.y) },
        )
    }

    @Test
    fun handkerchiefTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Handkerchief
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(theta + r) * r, dst.x) },
            { assertEquals(cos(theta - r) * r, dst.y) },
        )
    }

    @Test
    fun heartTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Heart
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(theta * r) * r, dst.x) },
            { assertEquals(-cos(theta * r) * r, dst.y) },
        )
    }

    @Test
    fun horseshoeTest() {
        val x = 10.0
        val y = 8.0
        val r = sqrt(x * x + y * y)
        val transformer = Horseshoe
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(1 / r * (x - y) * (x + y), dst.x) },
            { assertEquals(1 / r * 2 * x * y, dst.y) },
        )
    }

    @Test
    fun hyperbolicTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Hyperbolic
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(theta) / r, dst.x) },
            { assertEquals(cos(theta) * r, dst.y) },
        )
    }

    @Test
    fun linearTest() {
        val x = 10.0
        val y = 8.0
        val transformer = Linear
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(x, dst.x) },
            { assertEquals(y, dst.y) },
        )
    }

    @Test
    fun polarTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Polar
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(theta / PI, dst.x) },
            { assertEquals(r - 1, dst.y) },
        )
    }

    @Test
    fun sinusoidalTest() {
        val x = 10.0
        val y = 8.0
        val transformer = Sinusoidal
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(sin(x), dst.x) },
            { assertEquals(sin(y), dst.y) },
        )
    }

    @Test
    fun sphericalTest() {
        val x = 10.0
        val y = 8.0
        val r = sqrt(x * x + y * y)
        val transformer = Spherical
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(x / (r * r), dst.x) },
            { assertEquals(y / (r * r), dst.y) },
        )
    }

    @Test
    fun spiralTest() {
        val x = 10.0
        val y = 8.0
        val theta = atan(x / y)
        val r = sqrt(x * x + y * y)
        val transformer = Spiral
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(1 / r * (cos(theta) + sin(r)), dst.x) },
            { assertEquals(1 / r * (sin(theta) - cos(r)), dst.y) },
        )
    }

    @Test
    fun squareTest() {
        val x = 10.0
        val y = 8.0
        val transformer = Square
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertTrue(dst.x >= -0.5) },
            { assertTrue(dst.x <= 0.5) },
            { assertTrue(dst.y >= -0.5) },
            { assertTrue(dst.y <= 0.5) },
        )
    }

    @Test
    fun swirlTest() {
        val x = 10.0
        val y = 8.0
        val r = sqrt(x * x + y * y)
        val transformer = Swirl
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(x * sin(r * r) - y * cos(r * r), dst.x) },
            { assertEquals(x * cos(r * r) + y * sin(r * r), dst.y) },
        )
    }

    @Test
    fun wavesTest() {
        val x = 10.0
        val y = 8.0
        val transformer = Waves
        val dst = Coordinates(0.0, 0.0)
        transformer.transform(x, y, params, Random, dst)
        assertAll(
            { assertEquals(x + params.b * sin(y / (params.c * params.c)), dst.x) },
            { assertEquals(y + params.e * sin(x / (params.f * params.f)), dst.y) },
        )
    }

    companion object {
        private val params = AffineParams(
            1.0,
            2.0,
            3.0,
            4.0,
            5.0,
            6.0,
            RGBTriple(0, 0, 0),
        )
    }
}
