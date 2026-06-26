package com.konsli.database

import org.jetbrains.exposed.dao.id.IntIdTable


/**
 * Объект, описывающий таблицу 'movies'.
 * id генерируется автоматически (по умолчанию в Exposed).
 */
object MoviesTable : IntIdTable("movies") {
    val title = varchar("title", 255)
    val director = varchar("director", 255)
    val releaseYear = integer("release_year")
    val imdbRating = double("imdb_rating")
    val description = text("description")
}

/*
{"title":"Побег из Шоушенка",
    "director": "Фрэнк Дарабонт",
    "releaseYear":"1994",
    "imdbRating":"9.1",
    "description":"Бухгалтер Энди Дюфрейн обвинён в убийстве собственной жены и её любовника. Оказавшись в тюрьме под названием Шоушенк, он сталкивается с жестокостью и беззаконием, царящими по обе стороны решётки. Каждый, кто попадает в эти стены, становится их рабом до конца жизни. Но Энди, обладающий живым умом и доброй душой, находит подход как к заключённым, так и к охранникам, добиваясь их особого к себе расположения."
}*/
