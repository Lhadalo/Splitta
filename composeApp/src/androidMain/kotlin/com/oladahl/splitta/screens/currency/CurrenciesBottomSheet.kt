package com.oladahl.splitta.screens.currency

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.common.component.AnimatedBottomSheet
import com.oladahl.splitta.common.component.SplittaHorizontalDivider
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrenciesBottomSheet(
    isVisible: Boolean,
    onDismissRequest: () -> Unit
) {
    val viewModel = koinViewModel<CurrenciesViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    AnimatedBottomSheet(
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        isVisible = isVisible,
        onDismissRequest = onDismissRequest,
        modifier = Modifier.statusBarsPadding()
    ) {
        CurrenciesBottomSheetContent(
            state = state
        )
    }
}

@Composable
private fun CurrenciesBottomSheetContent(
    state: CurrenciesScreenState
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(
                top = Padding.large
            )
        ) {
            item {
                Text(
                    text = "Suggested",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(
                        horizontal = Padding.medium,
                        vertical = Padding.small
                    )
                )
            }
            // TODO: Crashes if providing currency code as key
            itemsWithDivider(state.suggestedCurrencies) { currency ->
                CurrencyItem(
                    currency = currency,
                    onClick = { }
                )
            }

            item {
                Text(
                    text = "All",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier
                        .padding(Padding.medium)
                )
            }

            itemsWithDivider(state.currencies, key = { it.code }) { currency ->
                CurrencyItem(
                    currency = currency,
                    onClick = { }
                )
            }
        }

        if (state.isLoading) {
            CircularProgressIndicator()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrenciesBottomSheetPreview() {
    SplittaTheme {
        CurrenciesBottomSheetContent(
            state = CurrenciesScreenState(
                isLoading = false,
                currencies = CurrencyUI.forPreviews()

            )
        )
    }
}