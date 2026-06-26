package com.konsli.services

import com.konsli.database.AwardsTable
import com.konsli.models.Award
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.transactions.transaction

/**
 * Сервис для управления наградами.
 */
class AwardService(private val db: Database) {

    /**
     * Добавляет награду для указанного фильма.
     * Возвращает ID созданной записи.
     */
    fun create(movieId: Int, award: Award): Int = transaction(db) {
        AwardsTable.insertAndGetId {
            it[AwardsTable.movieId] = movieId
            it[AwardsTable.name] = award.name
            it[AwardsTable.year] = award.year
        }.value
    }

    /**
     * Возвращает все награды, принадлежащие фильму с заданным ID.
     */
    fun getForMovie(movieId: Int): List<Award> = transaction(db) {
        AwardsTable.select { AwardsTable.movieId eq movieId }
            .map {
                Award(
                    name = it[AwardsTable.name],
                    year = it[AwardsTable.year]
                )
            }
    }

    /**
     * Читает конкретную награду по её ID.
     */
    fun getById(id: Int): Award? = transaction(db) {
        AwardsTable.select { AwardsTable.id eq id }
            .map {
                Award(
                    name = it[AwardsTable.name],
                    year = it[AwardsTable.year]
                )
            }
            .singleOrNull()
    }

    /**
     * Удаляет награду по ID.
     */
    fun delete(id: Int) {
        transaction(db) {
            AwardsTable.deleteWhere { AwardsTable.id eq id }
        }
    }
}