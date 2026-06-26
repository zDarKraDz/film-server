package com.konsli.services

import com.konsli.database.MoviesTable
import com.konsli.models.Movie
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.transactions.transaction

/**
 * Сервис для работы с фильмами. Все методы выполняются в транзакции Exposed.
 */
class MovieService(private val db: Database) {

    /**
     * Создание нового фильма. Возвращает сгенерированный ID.
     */
    fun create(movie: Movie): Int = transaction(db) {
        MoviesTable.insertAndGetId {
            it[title] = movie.title
            it[director] = movie.director
            it[releaseYear] = movie.releaseYear
            it[imdbRating] = movie.imdbRating
            it[description] = movie.description
        }.value // Int
    }

    /**
     * Чтение фильма по ID. Возвращает Movie? или null, если не найден.
     */
    fun read(id: Int): Movie? = transaction(db) {
        MoviesTable.select { MoviesTable.id eq id }
            .map {
                Movie(
                    title = it[MoviesTable.title],
                    director = it[MoviesTable.director],
                    releaseYear = it[MoviesTable.releaseYear],
                    imdbRating = it[MoviesTable.imdbRating],
                    description = it[MoviesTable.description]
                )
            }
            .singleOrNull()
    }

    /**
     * Получение всех фильмов. Возвращает список (может быть пустым).
     */
    fun getAll(): List<Movie> = transaction(db) {
        MoviesTable.selectAll()
            .map {
                Movie(
                    title = it[MoviesTable.title],
                    director = it[MoviesTable.director],
                    releaseYear = it[MoviesTable.releaseYear],
                    imdbRating = it[MoviesTable.imdbRating],
                    description = it[MoviesTable.description]
                )
            }
    }

    /**
     * Удаление фильма по ID. Каскадно удаляются и связанные награды (благодаря внешнему ключу).
     */
    fun delete(id: Int) {
        transaction(db) {
            MoviesTable.deleteWhere { MoviesTable.id eq id }
        }
    }
}