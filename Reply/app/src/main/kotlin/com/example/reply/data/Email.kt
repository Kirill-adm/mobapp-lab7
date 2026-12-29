package com.example.reply.data

import androidx.annotation.StringRes

/**
 * Письмо в одном из почтовых ящиков.
 *
 * subject и body — ссылки на строковые ресурсы: текст письма локализуется
 * так же, как остальной интерфейс.
 */
data class Email(
    val id: Long,
    val sender: Account,
    @param:StringRes val subject: Int = -1,
    @param:StringRes val body: Int = -1,
    val mailbox: MailboxType = MailboxType.Inbox,
    /** Относительное время получения, например «20 мин назад». */
    val createdAt: String = ""
)
