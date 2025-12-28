package ru.tacademy.hw4

import org.junit.jupiter.api.Assertions.assertInstanceOf
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import picocli.CommandLine
import ru.tacademy.hw4.exception.InvalidCountOfIterationsException
import ru.tacademy.hw4.exception.InvalidCountOfThreadsException
import ru.tacademy.hw4.exception.InvalidFunctionsException
import ru.tacademy.hw4.exception.InvalidGammaException
import ru.tacademy.hw4.exception.InvalidHeightException
import ru.tacademy.hw4.exception.InvalidSeedException
import ru.tacademy.hw4.exception.InvalidSymmetryLevelException
import ru.tacademy.hw4.exception.InvalidWidthException
import java.util.stream.Stream
import kotlin.test.fail

class InvalidInputTest {
    private fun base(option: String, value: String, exceptionClass: Class<*>) {
        try {
            CommandLine(Application())
                .parseArgs(option, value)
            fail("Exception expected to be thrown but was not thrown")
        } catch (e: Exception) {
            assertInstanceOf(exceptionClass, e.cause)
        }
    }

    @ParameterizedTest
    @MethodSource("invalidWidthArgumentsSource")
    fun `WHEN invalid width is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidWidthException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidHeightArgumentsSource")
    fun `WHEN invalid height is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidHeightException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidCountOfIterationsArgumentsSource")
    fun `WHEN invalid count of iterations is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidCountOfIterationsException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidCountOfThreadsArgumentsSource")
    fun `WHEN invalid count of threads is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidCountOfThreadsException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidSeedArgumentsSource")
    fun `WHEN invalid seed is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidSeedException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidGammaArgumentsSource")
    fun `WHEN invalid gamma is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidGammaException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidSymmetryLevelArgumentsSource")
    fun `WHEN invalid symmetry level is given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidSymmetryLevelException::class.java)
    }

    @ParameterizedTest
    @MethodSource("invalidFunctionsArgumentsSource")
    fun `WHEN invalid functions are given THEN corresponding exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value, InvalidFunctionsException::class.java)
    }

    private companion object {
        val argsProducer1 = { option: String ->
            listOf(
                Arguments.of(option, "0"),
                Arguments.of(option, "-1"),
                Arguments.of(option, "-2"),
                Arguments.of(option, "abc"),
            )
        }

        val argsProducer2 = { option: String ->
            listOf(
                Arguments.of(option, "x+12"),
                Arguments.of(option, "1+2"),
                Arguments.of(option, "s"),
                Arguments.of(option, "abc"),
            )
        }

        val argsProducer3 = { option: String ->
            listOf(
                Arguments.of(option, "swirl:1.0;cross:1.0"),
                Arguments.of(option, "shwirlpp:1.0,cross:1.0"),
                Arguments.of(option, "shwirlpp:1.0"),
                Arguments.of(option, ":2"),
            )
        }

        fun getStreamOfArguments(
            options: List<String>,
            producer: (String) -> List<Arguments> = argsProducer1,
        ): Stream<Arguments> {
            return Stream.of(
                *options
                    .map { option -> producer(option) }
                    .reduce { a, b -> a + b }
                    .toTypedArray(),
            )
        }

        @JvmStatic
        fun invalidWidthArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--width", "-w"))
        }

        @JvmStatic
        fun invalidHeightArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--height", "-h"))
        }

        @JvmStatic
        fun invalidCountOfIterationsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--iteration-count", "-i"))
        }

        @JvmStatic
        fun invalidCountOfThreadsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--threads", "-t"))
        }

        @JvmStatic
        fun invalidSymmetryLevelArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--symmetry-level", "-s"))
        }

        @JvmStatic
        fun invalidSeedArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--seed"), argsProducer2)
        }

        @JvmStatic
        fun invalidGammaArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--gamma", "-g"))
        }

        @JvmStatic
        fun invalidFunctionsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--functions", "-f"), argsProducer3)
        }
    }
}
