package com.example.reply.data

/**
 * Отправитель письма.
 *
 * Вместо фотографий использую инициалы и цвет круга: набор аватаров
 * не нужен, а список выглядит так же узнаваемо.
 */
data class Account(
    val id: Long,
    val name: String,
    val initials: String,
    /** ARGB-цвет круга; хранится Int, чтобы слой данных не зависел от Compose. */
    val avatarColor: Int
)
