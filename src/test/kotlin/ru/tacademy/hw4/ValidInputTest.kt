package ru.tacademy.hw4

import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import picocli.CommandLine
import java.util.stream.Stream

class ValidInputTest {
    private fun base(option: String, value: String) {
        assertDoesNotThrow {
            CommandLine(Application())
                .parseArgs(option, value)
        }
    }

    @ParameterizedTest
    @MethodSource("validWidthArgumentsSource")
    fun `WHEN valid width is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validHeightArgumentsSource")
    fun `WHEN valid height is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validCountOfIterationsArgumentsSource")
    fun `WHEN valid count of iterations is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validCountOfThreadsArgumentsSource")
    fun `WHEN valid count of threads is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validSeedArgumentsSource")
    fun `WHEN valid seed is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validGammaArgumentsSource")
    fun `WHEN valid gamma is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validSymmetryLevelArgumentsSource")
    fun `WHEN valid symmetry level is given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    @ParameterizedTest
    @MethodSource("validFunctionsArgumentsSource")
    fun `WHEN valid functions are given THEN no exception is thrown`(
        option: String,
        value: String,
    ) {
        base(option, value)
    }

    private companion object {
        val argsProducer1 = { option: String ->
            listOf(
                Arguments.of(option, "1"),
                Arguments.of(option, "2"),
                Arguments.of(option, "3"),
                Arguments.of(option, "228"),
            )
        }

        val argsProducer2 = { option: String ->
            listOf(
                Arguments.of(option, "100"),
                Arguments.of(option, "-200"),
                Arguments.of(option, "34"),
                Arguments.of(option, "0"),
            )
        }

        val argsProducer3 = { option: String ->
            listOf(
                Arguments.of(option, "swirl:1.0,cross:1.0"),
                Arguments.of(option, "diamond:0.7,Cross:1.0"),
                Arguments.of(option, "Square:1.0"),
                Arguments.of(option, "spiral:2"),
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
        fun validWidthArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--width", "-w"))
        }

        @JvmStatic
        fun validHeightArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--height", "-h"))
        }

        @JvmStatic
        fun validCountOfIterationsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--iteration-count", "-i"))
        }

        @JvmStatic
        fun validCountOfThreadsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--threads", "-t"))
        }

        @JvmStatic
        fun validSymmetryLevelArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--symmetry-level", "-s"))
        }

        @JvmStatic
        fun validSeedArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--seed"), argsProducer2)
        }

        @JvmStatic
        fun validGammaArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--gamma", "-g"))
        }

        @JvmStatic
        fun validFunctionsArgumentsSource(): Stream<Arguments> {
            return getStreamOfArguments(listOf("--functions", "-f"), argsProducer3)
        }
    }
}
