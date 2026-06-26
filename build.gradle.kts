plugins {
    kotlin("jvm") version "1.9.20"
    id("io.ktor.plugin") version "2.3.5"
    kotlin("plugin.serialization") version "1.9.0"
}

group = "com.konsli"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("com.konsli.ApplicationKt")
}

repositories {
    mavenCentral()
}

dependencies {
    // Ktor
    implementation("io.ktor:ktor-server-netty:2.3.5")
    implementation("io.ktor:ktor-server-content-negotiation:2.3.5")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.5")

    // Exposed (JDBC)
    implementation("org.jetbrains.exposed:exposed-core:0.47.0")
    implementation("org.jetbrains.exposed:exposed-dao:0.47.0")
    implementation("org.jetbrains.exposed:exposed-jdbc:0.47.0")

    // JDBC-драйвер H2 (в памяти или файл)
    implementation("com.h2database:h2:2.2.224")

    // Логирование (опционально)
    implementation("ch.qos.logback:logback-classic:1.4.11")
}