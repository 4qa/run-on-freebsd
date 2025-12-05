@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    `maven-publish`

}

group = "org.example.project"
version = "1.0-SNAPSHOT"

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    linuxX64()
    js{
        browser()
    }

    wasmJs{
        browser()
    }

    jvm()

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines)
            // put your Multiplatform dependencies here
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

tasks.register("ok"){
    dependsOn(":assemble")
    dependsOn(":compileKotlinJvm")
    dependsOn(":compileKotlinIosArm64")
    dependsOn(":publishToMavenLocal")
}


tasks.register("neok"){
    dependsOn(":commonizeNativeDistribution")
}
