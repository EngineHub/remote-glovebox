import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    application
    alias(libs.plugins.crankcase.common)
    alias(libs.plugins.crankcase.licensing)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

kotlin.compilerOptions {
    jvmTarget = JvmTarget.JVM_17
    optIn = listOf("kotlin.RequiresOptIn")
}

application.mainClass.set("org.enginehub.rglovebox.MainKt")

dependencies {
    implementation(platform(libs.kotlin.bom))

    implementation(platform(libs.coroutines.bom))
    implementation(libs.coroutines.core)
    implementation(libs.coroutines.jdk8)

    implementation(platform(libs.ktor.bom))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.cachingHeaders)
    implementation(libs.ktor.server.callLogging)
    implementation(libs.ktor.server.defaultHeaders)
    implementation(libs.ktor.server.statusPages)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)

    implementation(libs.clikt)

    implementation(libs.slf4j.api)
    implementation(libs.logback.classic)
    implementation(libs.logback.core)
    implementation(libs.kotlinLogging)

    implementation(libs.guava)
    implementation(libs.jimfs)
    implementation(libs.mapdb)

    implementation(platform(libs.jackson.bom))
    implementation(libs.jackson.core)
    implementation(libs.jackson.databind)
    implementation(libs.jackson.annotations)
    implementation(libs.jackson.dataformat.xml)
    runtimeOnly(libs.woodstox.core)
    implementation(libs.jackson.module.kotlin)
}
