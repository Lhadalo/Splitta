package com.oladahl.splitta.screens.conversion

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@Composable
fun ConversionRoute() {
    val viewModel = koinViewModel<ConversionViewModel>()

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button({
            viewModel.loadExchangeRates()
        }) {
            Text("Fetch Exchange Rates")
        }
    }
}

@Composable
private fun ConversionScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) {
        Text(text = "ConversionScreen")
    }
}

@Composable
@Preview
fun ConversionScreenPreview() {
    SplittaTheme() {
        ConversionScreen()
    }
}
