package com.oladahl.splitta.screens.overview

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.oladahl.splitta.component.SplittaAppBar
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun OverviewRoute() {
    OverviewScreen()
}

@Composable
private fun OverviewScreen() {
    Scaffold(topBar = { SplittaAppBar(title = "Overview") }) { innerPadding ->
        LazyColumn(
            modifier = Modifier,
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding()
            )
        ) {
            items(200) {
                Text("Item $it")
            }
        }
    }
}

@Composable
@Preview
fun OverviewScreenPreview() {
    SplittaTheme() {
        OverviewScreen()
    }
}
