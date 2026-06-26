package com.konsli.routes

import com.konsli.models.Award
import com.konsli.services.AwardService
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
 * Маршруты для работы с наградами.
 * Относятся к конкретному фильму или напрямую к награде.
 */
fun Route.awardRoutes(
    awardService: AwardService,
    movieService: MovieService
) {
    // Добавить награду фильму
    post("/movies/{movieId}/awards") {
        val movieId = call.parameters["movieId"]?.toIntOrNull()
            ?: return@post call.respond(HttpStatusCode.BadRequest, "Invalid movie ID")

        // Проверяем, существует ли фильм
        val movieExists = withContext(Dispatchers.IO) {
            movieService.read(movieId) != null
        }
        if (!movieExists) {
            return@post call.respond(HttpStatusCode.NotFound, "Movie not found")
        }

        val award = call.receive<Award>()
        val id = withContext(Dispatchers.IO) {
            awardService.create(movieId, award)
        }
        call.respond(HttpStatusCode.Created, mapOf("id" to id))
    }

    // Получить все награды фильма
    get("/movies/{movieId}/awards") {
        val movieId = call.parameters["movieId"]?.toIntOrNull()
            ?: return@get call.respond(HttpStatusCode.BadRequest, "Invalid movie ID")
        val awards = withContext(Dispatchers.IO) {
            awardService.getForMovie(movieId)
        }
        call.respond(awards)
    }

    // Получить конкретную награду по её ID
    get("/awards/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
            ?: return@get call.respond(HttpStatusCode.BadRequest, "Invalid award ID")
        val award = withContext(Dispatchers.IO) {
            awardService.getById(id)
        }
        if (award == null) call.respond(HttpStatusCode.NotFound)
        else call.respond(award)
    }

    // Удалить награду
    delete("/awards/{id}") {
        val id = call.parameters["id"]?.toIntOrNull()
            ?: return@delete call.respond(HttpStatusCode.BadRequest, "Invalid award ID")
        withContext(Dispatchers.IO) {
            awardService.delete(id)
        }
        call.respond(HttpStatusCode.NoContent)
    }
}