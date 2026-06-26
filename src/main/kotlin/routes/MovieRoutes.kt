package com.konsli.routes

import com.konsli.models.Movie
import com.konsli.services.MovieService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Расширение для Route, добавляющее эндпоинты управления фильмами.
 * Все вызовы сервиса обёрнуты в withContext(Dispatchers.IO) для выноса блокирующих операций
 * из основного event-loop.
 */
fun Route.movieRoutes(service: MovieService) {
    // Создать фильм
    post("/movies") {
        val movie = call.receive<Movie>()
        val id = withContext(Dispatchers.IO) {
            service.create(movie)
        }
        call.respond(HttpStatusCode.Created, mapOf("id" to id))
    }

    // Получить все фильмы
    get("/movies") {
        val movies = withContext(Dispatchers.IO) {
            service.getAll()
        }
        call.respond(movies)
    }

    // Получить фильм по ID
    get("/movies/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
            ?: return@get call.respond(HttpStatusCode.BadRequest, "Invalid ID")
        val movie = withContext(Dispatchers.IO) {
            service.read(id)
        }
        if (movie == null) call.respond(HttpStatusCode.NotFound)
        else call.respond(movie)
    }

    // Удалить фильм (и все его награды)
    delete("/movies/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
            ?: return@delete call.respond(HttpStatusCode.BadRequest, "Invalid ID")
        withContext(Dispatchers.IO) {
            service.delete(id)
        }
        call.respond(HttpStatusCode.NoContent)
    }
}