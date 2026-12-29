package com.example.reply.ui

import com.example.reply.data.MailboxType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Проверка состояния Reply без эмулятора.
 *
 * Навигация здесь — это изменение флагов ViewModel, поэтому её
 * можно проверять обычным unit-тестом.
 */
class ReplyViewModelTest {

    private val viewModel = ReplyViewModel()

    @Test
    fun initialState_showsInboxHomepage() {
        val state = viewModel.uiState.value
        assertEquals(MailboxType.Inbox, state.currentMailbox)
        assertTrue(state.isShowingHomepage)
        assertEquals(5, state.currentMailboxEmails.size)
        assertEquals(state.currentMailboxEmails.first().id, state.currentSelectedEmail.id)
    }

    @Test
    fun updateCurrentMailbox_switchesListAndSelectsFirstEmail() {
        viewModel.updateCurrentMailbox(MailboxType.Sent)

        val state = viewModel.uiState.value
        assertEquals(MailboxType.Sent, state.currentMailbox)
        assertEquals(2, state.currentMailboxEmails.size)
        assertEquals(state.currentMailboxEmails.first().id, state.currentSelectedEmail.id)
    }

    @Test
    fun updateDetailsScreenStates_hidesHomepageAndSelectsEmail() {
        val email = viewModel.uiState.value.currentMailboxEmails.last()

        viewModel.updateDetailsScreenStates(email)

        val state = viewModel.uiState.value
        assertFalse(state.isShowingHomepage)
        assertEquals(email.id, state.currentSelectedEmail.id)
    }

    @Test
    fun resetHomeScreenStates_returnsToListWithoutChangingMailbox() {
        val email = viewModel.uiState.value.currentMailboxEmails.first()
        viewModel.updateDetailsScreenStates(email)

        viewModel.resetHomeScreenStates()

        val state = viewModel.uiState.value
        assertTrue(state.isShowingHomepage)
        assertEquals(MailboxType.Inbox, state.currentMailbox)
        assertEquals(email.id, state.currentSelectedEmail.id)
    }
}
