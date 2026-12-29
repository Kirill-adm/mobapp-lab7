package com.example.lunchtray.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.lunchtray.R
import com.example.lunchtray.data.MenuItem
import com.example.lunchtray.ui.theme.LunchTrayTheme

/**
 * Чек: состав заказа и итоговая сумма.
 *
 * Для каждой позиции строка выводится только если она выбрана, поэтому
 * чек всегда совпадает с тем, что пользователь реально отметил.
 */
@Composable
fun CheckoutScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onSendButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalLabel = rememberPriceLabel(orderUiState.total)

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            Text(
                text = stringResource(R.string.your_order),
                style = MaterialTheme.typography.headlineMedium
            )
            OrderLine(
                labelRes = R.string.entree_label,
                item = orderUiState.entree
            )
            OrderLine(
                labelRes = R.string.side_dish_label,
                item = orderUiState.sideDish
            )
            OrderLine(
                labelRes = R.string.accompaniment_label,
                item = orderUiState.accompaniment
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_small))
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.total_label),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = totalLabel,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = onCancelButtonClicked
            ) {
                Text(text = stringResource(R.string.cancel))
            }
            Button(
                modifier = Modifier.weight(1f),
                onClick = onSendButtonClicked
            ) {
                Text(text = stringResource(R.string.send))
            }
        }
    }
}

@Composable
private fun OrderLine(labelRes: Int, item: MenuItem?) {
    if (item == null) return
    val priceLabel = rememberPriceLabel(item.price)
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.outline,
            modifier = Modifier
                .weight(1f)
                .padding(end = dimensionResource(R.dimen.padding_small))
        )
        Text(
            text = stringResource(item.nameRes),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = priceLabel,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
fun CheckoutScreenPreview() {
    LunchTrayTheme {
        CheckoutScreen(
            orderUiState = OrderUiState(
                entree = MenuItem(R.string.entree_salmon, 8.99),
                sideDish = MenuItem(R.string.side_rice, 2.99),
                accompaniment = MenuItem(R.string.accompaniment_ketchup, 0.99)
            ),
            onCancelButtonClicked = {},
            onSendButtonClicked = {}
        )
    }
}
