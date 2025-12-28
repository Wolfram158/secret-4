package ru.tacademy.hw4.converter

import picocli.CommandLine

open class DoubleTypeConverterWithRange(
    private val min: Double,
    private val max: Double,
    private val onConvertFailure: (value: String) -> Nothing,
) : CommandLine.ITypeConverter<java.lang.Double> {
    override fun convert(value: String): java.lang.Double {
        return try {
            val count = value.toDouble()
            if (count !in min..max) {
                onConvertFailure(value)
            }
            java.lang.Double.valueOf(count) as java.lang.Double
        } catch (_: NumberFormatException) {
            onConvertFailure(value)
        }
    }
}
