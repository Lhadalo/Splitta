package com.oladahl.splitta.screens.conversion

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.model.CurrencyUI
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
    state: CurrenciesScreenState,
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
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Currencies",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { systemPadding ->
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(systemPadding)
            ) {
                items(state.currencies) { currency ->
                    CurrencyItem(
                        currency = currency,
                        onClick = { onCurrencyClick(currency) }
                    )
                    HorizontalDivider()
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
            state = CurrenciesScreenState(),
            onCurrencyClick = {},
            onDismissCurrencyDetail = {}
        )
    }
}
