package com.konsli.plugins

import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

/**
 * Базовые маршруты (корневой путь и пример с JSON).
 */
fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello, World! Ktor with Exposed")
        }
        get("/json") {
            call.respond(mapOf("status" to "ok"))
        }
    }
}