package com.example.reply.data

import androidx.annotation.StringRes
import com.example.reply.R

/**
 * Почтовые папки приложения.
 *
 * Заголовок хранится как ресурс, а не строкой: при смене языка он
 * подставляется автоматически.
 */
enum class MailboxType(@param:StringRes val title: Int) {
    Inbox(R.string.tab_inbox),
    Sent(R.string.tab_sent),
    Drafts(R.string.tab_drafts),
    Spam(R.string.tab_spam)
}
