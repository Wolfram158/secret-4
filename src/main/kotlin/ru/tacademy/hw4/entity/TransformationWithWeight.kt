package ru.tacademy.hw4.entity

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.encoding.decodeStructure
import kotlinx.serialization.encoding.encodeStructure
import ru.tacademy.hw4.transformation.variants.Linear
import ru.tacademy.hw4.transformation.variants.Transformer

@Serializable(with = TransformationWithWeight.Companion.Serializer::class)
data class TransformationWithWeight(
    val name: String,
    val transformer: Transformer,
    val weight: Double,
) {
    companion object {
        class Serializer : KSerializer<TransformationWithWeight> {
            override val descriptor: SerialDescriptor =
                buildClassSerialDescriptor("TransformationWithWeight") {
                    element("name", String.serializer().descriptor)
                    element("weight", Double.serializer().descriptor)
                }

            override fun serialize(
                encoder: Encoder,
                value: TransformationWithWeight,
            ) {
                encoder.encodeStructure(descriptor) {
                    encodeStringElement(descriptor, 0, value.name)
                    encodeDoubleElement(descriptor, 1, value.weight)
                }
            }

            override fun deserialize(decoder: Decoder): TransformationWithWeight {
                return decoder.decodeStructure(descriptor) {
                    var transformer: Transformer = Linear
                    var name = "linear"
                    var weight = 1.0

                    while (true) {
                        when (val index = decodeElementIndex(descriptor)) {
                            0 -> {
                                name = decodeStringElement(descriptor, 0)
                                transformer = try {
                                    Transformer.fromString(name)
                                } catch (_: Exception) {
                                    throw SerializationException("Unknown transformer: $name")
                                }
                            }

                            1 -> weight = decodeDoubleElement(descriptor, 1)

                            CompositeDecoder.DECODE_DONE -> break

                            else -> throw SerializationException("Unknown index: $index")
                        }
                    }

                    TransformationWithWeight(
                        name = name,
                        transformer = transformer,
                        weight = weight,
                    )
                }
            }
        }
    }
}
