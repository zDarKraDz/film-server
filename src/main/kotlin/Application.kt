package com.konsli

import io.ktor.server.application.Application

fun Application.rootModule() {
    configureExposed()
    configureSerialization()
    configureRouting()
}
