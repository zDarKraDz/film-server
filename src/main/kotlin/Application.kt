package com.konsli

import com.konsli.plugins.configureExposed
import com.konsli.plugins.configureRouting
import com.konsli.plugins.configureSerialization
import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty

/**
 * Главная функция запускает Ktor-сервер на порту 8081.
 * В качестве движка используется Netty (неблокирующий).
 * Модуль приложения собирается из конфигурационных функций.
 */
fun main(args: Array<String>) {
    embeddedServer(Netty, port = 8081, host = "0.0.0.0") {
        rootModule()
    }.start(wait = true)
}

/**
 * Корневой модуль приложения – последовательно подключает плагины:
 *  - сериализация JSON (ContentNegotiation)
 *  - инициализация базы данных и создание таблиц
 *  - маршруты (routing)
 */
fun Application.rootModule() {
    configureSerialization()   // поддержка JSON
    configureExposed()         // база данных и сервисы
    configureRouting()         // остальные маршруты (например, "/")
}