package com.oladahl.splitta.screens.currency

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.oladahl.splitta.common.component.AnimatedBottomSheet
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrenciesBottomSheet(
    isVisible: Boolean,
    selectedCurrencyCode: CurrencyCode,
    state: CurrenciesState,
    onDismissRequest: () -> Unit,
    onCurrencySelected: (CurrencyUI) -> Unit
) {
    val selectedCurrency = remember(selectedCurrencyCode) {
        state.currencies.find { it.code == selectedCurrencyCode.name } ?: CurrencyUI.Default
    }

    AnimatedBottomSheet(
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false),
        isVisible = isVisible,
        onDismissRequest = onDismissRequest,
        modifier = Modifier.statusBarsPadding()
    ) {
        CurrenciesBottomSheetContent(
            selectedCurrency = selectedCurrency,
            state = state,
            onCurrencyClick = { onCurrencySelected(it) }
        )
    }
}

@Composable
private fun CurrenciesBottomSheetContent(
    selectedCurrency: CurrencyUI,
    state: CurrenciesState,
    onCurrencyClick: (CurrencyUI) -> Unit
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
            if (state.currencies.isNotEmpty()) {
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
                        onClick = { onCurrencyClick(currency) },
                        isChecked = currency.code == selectedCurrency.code
                    )
                }
            }

            if (state.currencies.isNotEmpty()) {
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
                        onClick = { onCurrencyClick(currency) },
                        isChecked = currency.code == selectedCurrency.code
                    )
                }
            }
        }

        if (state.currencies.isEmpty()) {
            Text(
                text = "Could not get currencies. \n\nYou need have been connected to the internet at least once.",
                modifier = Modifier
                    .padding(Padding.medium)
            )
        } else if (state.isLoading) {
            CircularProgressIndicator()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrenciesBottomSheetPreview() {
    SplittaTheme {
        CurrenciesBottomSheetContent(
            selectedCurrency = CurrencyUI.Default,
            state = CurrenciesState(
                isLoading = false,
                currencies = CurrencyUI.forPreviews()
            ),
            onCurrencyClick = {}
        )
    }
}