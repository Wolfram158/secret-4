plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.spotless)
    id("jacoco")
    application
}

group = "ru.tacademy"
version = "1.0"

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.2.0")
    implementation(libs.kotlin.coroutines.core)
    implementation(libs.kotlin.serialization.json)
    implementation(libs.picocli.core)
    implementation(libs.slf4j.api)
    implementation(libs.slf4j.simple)

    kapt(libs.picocli.codegen)

    testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
    testImplementation("org.assertj:assertj-core:3.24.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")

    testImplementation(kotlin("test"))
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(24)
    }
}

kotlin {
    jvmToolchain(24)
}

application {
    mainClass = "ru.tacademy.hw4.ApplicationKt"
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    classDirectories.setFrom(
        files(
            classDirectories.files.map {
                fileTree(it) {
                    exclude("**/measurement/Measurement*")
                }
            },
        ),
    )
    reports {
        xml.required.set(false)
        html.required.set(true)
        csv.required.set(false)
    }
}

tasks.jar {
    archiveBaseName.set("hw4-fractal-flame-kotlin")
    archiveVersion.set("1.0")
    manifest {
        attributes["Main-Class"] = application.mainClass
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from({
        configurations.runtimeClasspath.get()
            .filter { it.name.endsWith(".jar") }
            .map { zipTree(it) }
    })
}

tasks.build {
    dependsOn(tasks.jar)
}

spotless {
    kotlin {
        ktlint("0.50.0")
    }
    kotlinGradle {
        target("*gradle.kts", "buildSrc/**/*.kt")
        ktlint("0.50.0")
    }
}
