plugins {
    kotlin("jvm") version "2.2.20"
    kotlin("plugin.serialization") version "2.2.0"
    id("io.ktor.plugin") version "3.3.2"
}

group = "dev.sirtimme"
version = "0.0.1"

repositories {
    mavenCentral()
}

application {
    mainClass = "dev.sirtimme.ApplicationKt"
}

dependencies {
    implementation("io.ktor:ktor-server-netty")
    implementation("ch.qos.logback:logback-classic:1.5.20")
    implementation("io.ktor:ktor-server-core")
    implementation("io.ktor:ktor-server-sessions")
    implementation("io.ktor:ktor-server-auth")
    implementation("io.ktor:ktor-server-html-builder")
}
