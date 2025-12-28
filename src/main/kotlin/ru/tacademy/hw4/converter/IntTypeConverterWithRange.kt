package ru.tacademy.hw4.converter

import picocli.CommandLine

open class IntTypeConverterWithRange(
    private val min: Int,
    private val max: Int,
    private val onConvertFailure: (value: String) -> Nothing,
) : CommandLine.ITypeConverter<Integer> {
    override fun convert(value: String): Integer {
        return try {
            val count = value.toInt()
            if (count !in min..max) {
                onConvertFailure(value)
            }
            Integer.valueOf(count) as Integer
        } catch (_: NumberFormatException) {
            onConvertFailure(value)
        }
    }
}
