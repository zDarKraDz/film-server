package com.konsli.models

import kotlinx.serialization.Serializable

/**
 * DTO для фильма. Используется при приёме/отдаче JSON.
 * Поля соответствуют столбцам таблицы movies.
 */
@Serializable
data class Movie(
    val title: String,
    val director: String,
    val releaseYear: Int,
    val imdbRating: Double,
    val description: String
)