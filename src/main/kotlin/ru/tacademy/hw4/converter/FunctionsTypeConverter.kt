package ru.tacademy.hw4.converter

import picocli.CommandLine
import ru.tacademy.hw4.entity.TransformationWithWeight
import ru.tacademy.hw4.exception.InvalidFunctionsException
import ru.tacademy.hw4.transformation.variants.Transformer

object FunctionsTypeConverter : CommandLine.ITypeConverter<List<TransformationWithWeight>> {
    override fun convert(value: String): List<TransformationWithWeight> {
        val pairs = value.split(",")
        return try {
            buildList {
                pairs.forEach { pair ->
                    val keyValue = pair.split(":")
                    if (keyValue.size != 2) {
                        throw InvalidFunctionsException(pair)
                    }
                    val transformer = Transformer.fromString(keyValue[0])
                    val weightValue = keyValue[1].toDouble()
                    add(
                        TransformationWithWeight(
                            name = keyValue[0],
                            transformer = transformer,
                            weight = weightValue,
                        ),
                    )
                }
            }
        } catch (_: Exception) {
            throw InvalidFunctionsException(value)
        }
    }
}
