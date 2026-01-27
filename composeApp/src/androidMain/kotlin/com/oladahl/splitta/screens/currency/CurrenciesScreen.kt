package com.oladahl.splitta.screens.currency

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@Composable
fun CurrenciesRoute() {
    val viewModel = koinViewModel<CurrenciesViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    CurrenciesScreen(
        state = state,
        onCurrencyClick = { viewModel.showDialog(it) },
        onDismissCurrencyDetail = { viewModel.hideDialog() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CurrenciesScreen(
    state: CurrenciesState,
    onCurrencyClick: (CurrencyUI) -> Unit,
    onDismissCurrencyDetail: () -> Unit
) {
    if (state.selectedCurrency != null) {
        CurrencyDetailDialog(
            currency = state.selectedCurrency,
            onDismissRequest = onDismissCurrencyDetail
        )
    }

    Scaffold(
        topBar = { SplittaAppBar(title = "Currencies") },
        modifier = Modifier.fillMaxSize()
    ) { systemPadding ->
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = PaddingValues(
                    top = systemPadding.calculateTopPadding() + Padding.medium,
                    bottom = systemPadding.calculateBottomPadding()
                )
            ) {
                itemsWithDivider(state.currencies, key = { it.code }) { currency ->
                    CurrencyItem(
                        currency = currency,
                        onClick = { onCurrencyClick(currency) },
                        isChecked = true
                    )
                }
            }

            if (state.isLoading) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
@Preview
fun ConversionScreenPreview() {
    SplittaTheme() {
        CurrenciesScreen(
            state = CurrenciesState(),
            onCurrencyClick = {},
            onDismissCurrencyDetail = {}
        )
    }
}
