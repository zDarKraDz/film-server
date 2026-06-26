package com.konsli.models

import kotlinx.serialization.Serializable

/**
 * DTO для награды. Содержит название и год получения.
 * ID назначается БД, поэтому здесь его нет.
 */
@Serializable
data class Award(
    val name: String,
    val year: Int
)