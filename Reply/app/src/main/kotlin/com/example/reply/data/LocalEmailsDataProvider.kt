package com.example.reply.data

import com.example.reply.R

/**
 * Демонстрационные письма.
 *
 * В реальном приложении данные пришли бы из сети или базы, но интерфейс
 * уже отделён: экраны получают готовый список и не знают его источника.
 */
object LocalEmailsDataProvider {

    private val accounts: Map<Long, Account> = listOf(
        Account(1, "Google", "G", 0xFF1E88E5.toInt()),
        Account(2, "Кайла", "К", 0xFF00897B.toInt()),
        Account(3, "Пётр", "П", 0xFF6D4C41.toInt()),
        Account(4, "Морган", "М", 0xFF8E24AA.toInt()),
        Account(5, "Ирина", "И", 0xFFD81B60.toInt()),
        Account(6, "Роман", "Р", 0xFF3949AB.toInt()),
        Account(7, "Стася", "С", 0xFFF4511E.toInt()),
        Account(8, "Отдел призов", "!", 0xFFB71C1C.toInt()),
        Account(9, "Эмилия", "Э", 0xFF00838F.toInt())
    ).associateBy { it.id }

    private fun account(id: Long): Account = accounts.getValue(id)

    /**
     * Письмо, выбранное при запуске: детали на широком экране
     * не должны быть пустыми.
     */
    val defaultEmail: Email = getEmails(MailboxType.Inbox).first()

    /**
     * Возвращает письма конкретной папки.
     *
     * Список строится заново: для демонстрации объём мал, а вызывающая
     * сторона получает неизменяемый снимок.
     */
    fun getEmails(mailboxType: MailboxType): List<Email> = allEmails().filter { it.mailbox == mailboxType }

    private fun allEmails(): List<Email> = listOf(
        Email(
            id = 1,
            sender = account(1),
            subject = R.string.subject_package,
            body = R.string.body_package,
            mailbox = MailboxType.Inbox,
            createdAt = "20 мин назад"
        ),
        Email(
            id = 2,
            sender = account(2),
            subject = R.string.subject_mask,
            body = R.string.body_mask,
            mailbox = MailboxType.Inbox,
            createdAt = "1 ч назад"
        ),
        Email(
            id = 3,
            sender = account(3),
            subject = R.string.subject_call,
            body = R.string.body_call,
            mailbox = MailboxType.Inbox,
            createdAt = "3 ч назад"
        ),
        Email(
            id = 4,
            sender = account(4),
            subject = R.string.subject_photos,
            body = R.string.body_photos,
            mailbox = MailboxType.Inbox,
            createdAt = "вчера"
        ),
        Email(
            id = 5,
            sender = account(9),
            subject = R.string.subject_lunch,
            body = R.string.body_lunch,
            mailbox = MailboxType.Inbox,
            createdAt = "2 дня назад"
        ),
        Email(
            id = 6,
            sender = account(5),
            subject = R.string.subject_friday,
            body = R.string.body_friday,
            mailbox = MailboxType.Sent,
            createdAt = "понедельник"
        ),
        Email(
            id = 7,
            sender = account(6),
            subject = R.string.subject_report,
            body = R.string.body_report,
            mailbox = MailboxType.Sent,
            createdAt = "5 дней назад"
        ),
        Email(
            id = 8,
            sender = account(7),
            subject = R.string.subject_vacation,
            body = R.string.body_vacation,
            mailbox = MailboxType.Drafts,
            createdAt = "сегодня"
        ),
        Email(
            id = 9,
            sender = account(8),
            subject = R.string.subject_prize,
            body = R.string.body_prize,
            mailbox = MailboxType.Spam,
            createdAt = "неделю назад"
        )
    )
}
