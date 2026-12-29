package com.example.reply.ui

import com.example.reply.data.Email
import com.example.reply.data.LocalEmailsDataProvider
import com.example.reply.data.MailboxType

/**
 * Состояние всего приложения Reply.
 *
 * isShowingHomepage управляет переключением «список — детали» на телефоне:
 * отдельного NavHost здесь нет, навигация выражается состоянием.
 */
data class ReplyUiState(
    val currentMailbox: MailboxType = MailboxType.Inbox,
    val isShowingHomepage: Boolean = true,
    val currentSelectedEmail: Email = LocalEmailsDataProvider.defaultEmail,
    val currentMailboxEmails: List<Email> = LocalEmailsDataProvider.getEmails(MailboxType.Inbox)
)
