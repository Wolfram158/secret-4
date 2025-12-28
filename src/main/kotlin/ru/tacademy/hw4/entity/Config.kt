package ru.tacademy.hw4.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import ru.tacademy.hw4.transformation.variants.Linear

@Serializable
data class Config(
    @SerialName("size") val size: Size = defaultSize,
    @SerialName("iteration_count") val iterationCount: Int = DEFAULT_ITERATION_COUNT,
    @SerialName("output_path") val outputPath: String = DEFAULT_OUTPUT_PATH,
    @SerialName("threads") val threads: Int = DEFAULT_THREADS_COUNT,
    @SerialName("seed") val seed: Int = DEFAULT_SEED,
    @SerialName("functions") val functions: List<TransformationWithWeight> = defaultFunctions,
    @Transient @SerialName("affine_params") val affineParams: AffineParams = defaultAffineParams,
    @SerialName("affine_transformation_count") val affineCount: Int = DEFAULT_AFFINE_COUNT,
    @SerialName("gamma") val gamma: Double = DEFAULT_GAMMA,
    @SerialName("is_gamma_enabled") val isGammaEnabled: Boolean = IS_GAMMA_ENABLED,
    @SerialName("symmetry_level") val symmetryLevel: Int = DEFAULT_SYMMETRY_LEVEL,
    @SerialName("is_lock_free") val isLockFree: Boolean = DEFAULT_IS_LOCK_FREE,
) {
    companion object {
        private const val DEFAULT_IS_LOCK_FREE = false
        private const val DEFAULT_SYMMETRY_LEVEL = 1
        private const val IS_GAMMA_ENABLED = false
        private const val DEFAULT_GAMMA = 2.2
        private const val DEFAULT_AFFINE_COUNT = 10
        private const val DEFAULT_WIDTH = 1920
        private const val DEFAULT_HEIGHT = 1080
        private const val DEFAULT_SEED = 5
        private const val DEFAULT_OUTPUT_PATH = "result.png"
        private const val DEFAULT_THREADS_COUNT = 1
        private const val DEFAULT_ITERATION_COUNT = 2500
        private val defaultAffineParams by lazy {
            AffineParams(1.0, 1.0, 1.0, 1.0, 1.0, 1.0)
        }
        private val defaultSize by lazy {
            Size(
                width = DEFAULT_WIDTH,
                height = DEFAULT_HEIGHT,
            )
        }
        private val defaultFunctions = listOf(
            TransformationWithWeight(
                name = "linear",
                transformer = Linear,
                weight = 1.0,
            ),
        )
    }
}
