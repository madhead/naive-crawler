@file:Suppress("UnstableApiUsage")

plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

dependencies {
    implementation(platform(libs.kotlin.bom))
    implementation(libs.kotlin.stdlib.jdk8)
    implementation(libs.kotlinx.coroutines.core)

    implementation(libs.playwright)
    implementation(libs.jsoup)
}

application {
    mainClass.set("me.madhead.naivecrawler.MainKt")
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useJUnitJupiter()

            dependencies {
                implementation(libs.junit.jupiter.api)
                implementation(libs.junit.jupiter.params)
                implementation(libs.kotlinx.coroutines.test)
                implementation(libs.mockk)

                runtimeOnly(libs.junit.jupiter.engine)
            }

            targets.configureEach {
                testTask {
                    testLogging {
                        showStandardStreams = true
                    }
                }
            }
        }
    }
}
