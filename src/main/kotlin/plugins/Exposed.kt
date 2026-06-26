package com.konsli.plugins

import com.konsli.database.AwardsTable
import com.konsli.database.MoviesTable
import com.konsli.routes.awardRoutes
import com.konsli.routes.movieRoutes
import com.konsli.services.AwardService
import com.konsli.services.MovieService
import io.ktor.server.application.Application
import io.ktor.server.routing.routing
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

/**
 * Функция, вызываемая при старте приложения.
 * - Подключается к базе данных H2 (файловая) через JDBC.
 * - Создаёт таблицы, если их нет.
 * - Инициализирует сервисы и регистрирует все REST-маршруты.
 */
fun Application.configureExposed() {
    // 1. Подключение к БД (JDBC, не R2DBC)
    val database = Database.connect(
        url = "jdbc:h2:file:./movies-db;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
        driver = "org.h2.Driver",
        user = "root",
        password = ""
    )

    // 2. Создание таблиц (если не существуют)
    transaction(database) {
        SchemaUtils.create(MoviesTable, AwardsTable)
    }

    // 3. Создание экземпляров сервисов
    val movieService = MovieService(database)
    val awardService = AwardService(database)

    // 4. Регистрация маршрутов, связанных с фильмами и наградами
    routing {
        movieRoutes(movieService)
        awardRoutes(awardService, movieService)
        // Можно добавить другие маршруты
    }
}