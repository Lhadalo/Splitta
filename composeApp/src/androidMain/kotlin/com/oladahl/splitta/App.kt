package com.oladahl.splitta

import androidx.compose.runtime.Composable
import com.oladahl.splitta.navigation.SplittaNavigation
import com.oladahl.splitta.theme.SplittaTheme

@Composable
fun App() {
    SplittaTheme {
        SplittaNavigation()
    }
}