package com.example.lunchtray.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.example.lunchtray.R
import com.example.lunchtray.data.DataSource
import com.example.lunchtray.data.MenuItem
import com.example.lunchtray.ui.theme.LunchTrayTheme

/**
 * Один экран обслуживает три шага: основное блюдо, гарнир и напиток.
 *
 * Выбранный пункт запоминается как индекс, а не как MenuItem: Int входит
 * в набор типов, которые rememberSaveable умеет сохранять без кастомного
 * Saver, поэтому выбор переживает поворот экрана.
 */
@Composable
fun SelectMenuScreen(
    options: List<MenuItem>,
    onSelectionChanged: (MenuItem) -> Unit,
    onCancelButtonClicked: () -> Unit,
    onNextButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(-1) }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            options.forEachIndexed { index, item ->
                SelectMenuRow(
                    item = item,
                    selected = index == selectedIndex,
                    onClick = {
                        selectedIndex = index
                        onSelectionChanged(item)
                    },
                    modifier = Modifier.testTag("option_$index")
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
            // «Далее» недоступно, пока пункт не выбран: иначе в заказ
            // попадёт пустая позиция.
            Button(
                modifier = Modifier.weight(1f),
                enabled = selectedIndex >= 0,
                onClick = onNextButtonClicked
            ) {
                Text(text = stringResource(R.string.next))
            }
        }
    }
}

@Composable
private fun SelectMenuRow(
    item: MenuItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val priceLabel = rememberPriceLabel(item.price)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                role = Role.RadioButton,
                onClick = onClick
            )
            .padding(dimensionResource(R.dimen.padding_small)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Клик обрабатывает вся строка, поэтому у кружка onClick = null.
        RadioButton(selected = selected, onClick = null)
        Text(
            text = stringResource(item.nameRes),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .weight(1f)
                .padding(start = dimensionResource(R.dimen.padding_small))
        )
        Text(
            text = priceLabel,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.outline
        )
    }
}

@Preview
@Composable
fun SelectMenuScreenPreview() {
    LunchTrayTheme {
        SelectMenuScreen(
            options = DataSource.entrees,
            onSelectionChanged = {},
            onCancelButtonClicked = {},
            onNextButtonClicked = {}
        )
    }
}
