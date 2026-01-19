package com.oladahl.splitta

import androidx.compose.runtime.Composable
import com.oladahl.splitta.navigation.SplittaNavigation
import com.oladahl.splitta.screens.conversion.CurrenciesRoute
import com.oladahl.splitta.screens.overview.OverviewRoute
import com.oladahl.splitta.theme.SplittaTheme

@Composable
fun App() {
    SplittaTheme {
        SplittaNavigation()
    }
}