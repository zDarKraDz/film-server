package com.konsli.plugins

import io.ktor.server.application.*
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation

/**
 * Устанавливает плагин ContentNegotiation для автоматической сериализации/десериализации
 * объектов в JSON с помощью kotlinx.serialization.
 */
fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json()
    }
}