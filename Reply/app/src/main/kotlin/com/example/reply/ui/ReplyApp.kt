package com.example.reply.ui

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.reply.data.MailboxType
import com.example.reply.ui.utils.contentTypeFor
import com.example.reply.ui.utils.navigationTypeFor

/**
 * Корень приложения: по классу ширины выбирает тип навигации и раскладку.
 *
 * Ответственность за адаптив собрана в одном месте, поэтому экраны
 * не проверяют размер окна самостоятельно.
 */
@Composable
fun ReplyApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    viewModel: ReplyViewModel = viewModel()
) {
    val replyUiState by viewModel.uiState.collectAsState()

    // Решение об адаптиве вынесено в чистые функции: здесь остаются
    // только вызовы, а сами правила покрыты unit-тестами.
    val navigationType = navigationTypeFor(windowSize)
    val contentType = contentTypeFor(windowSize)

    ReplyHomeScreen(
        navigationType = navigationType,
        contentType = contentType,
        replyUiState = replyUiState,
        onTabPressed = { mailboxType: MailboxType ->
            viewModel.updateCurrentMailbox(mailboxType = mailboxType)
            viewModel.resetHomeScreenStates()
        },
        onEmailCardPressed = { email ->
            viewModel.updateDetailsScreenStates(email = email)
        },
        onDetailScreenBackPressed = {
            viewModel.resetHomeScreenStates()
        },
        modifier = modifier
    )
}
