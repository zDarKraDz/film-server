package com.konsli.database

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption

/**
 * Таблица 'awards' с внешним ключом на movies.id.
 * При удалении фильма награды также удаляются (CASCADE).
 */
object AwardsTable : IntIdTable("awards") {
    val movieId = reference("movie_id", MoviesTable.id, onDelete = ReferenceOption.CASCADE)
    val name = varchar("name", 255)
    val year = integer("year")
}