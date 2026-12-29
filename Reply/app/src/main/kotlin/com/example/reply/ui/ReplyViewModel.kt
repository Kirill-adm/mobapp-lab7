package com.example.reply.ui

import androidx.lifecycle.ViewModel
import com.example.reply.data.Email
import com.example.reply.data.LocalEmailsDataProvider
import com.example.reply.data.MailboxType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Единственный источник правды для экранов Reply.
 *
 * UI не хранит выбранную папку и письмо: он только вызывает методы
 * и перерисовывается по новому значению StateFlow.
 */
class ReplyViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        ReplyUiState(currentMailboxEmails = LocalEmailsDataProvider.getEmails(MailboxType.Inbox))
    )
    val uiState: StateFlow<ReplyUiState> = _uiState.asStateFlow()

    /**
     * Смена папки обновляет список и сразу выбирает первое письмо.
     *
     * Без этого на широком экране в панели деталей осталось бы письмо
     * из предыдущей папки — визуально это выглядит как ошибка.
     */
    fun updateCurrentMailbox(mailboxType: MailboxType) {
        val emails = LocalEmailsDataProvider.getEmails(mailboxType)
        _uiState.update { currentState ->
            currentState.copy(
                currentMailbox = mailboxType,
                currentMailboxEmails = emails,
                currentSelectedEmail = emails.firstOrNull() ?: currentState.currentSelectedEmail
            )
        }
    }

    /** Открытие письма: на телефоне это скроет список, на планшете — нет. */
    fun updateDetailsScreenStates(email: Email) {
        _uiState.update { currentState ->
            currentState.copy(isShowingHomepage = false, currentSelectedEmail = email)
        }
    }

    /** Возврат к списку писем. */
    fun resetHomeScreenStates() {
        _uiState.update { currentState -> currentState.copy(isShowingHomepage = true) }
    }
}
