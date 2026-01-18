package com.oladahl.splitta.screens.overview

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.screens.overview.component.PersonOverviewItem
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun OverviewRoute() {
    OverviewScreen()
}

@Composable
private fun OverviewScreen() {
    Scaffold(
        topBar = { SplittaAppBar(title = "Overview") },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + Padding.large,
                bottom = innerPadding.calculateBottomPadding()
            )
        ) {
            itemsWithDivider(
                items = Person.forPreviews(),
                key = { it.id }
            ) { person ->
                PersonOverviewItem(
                    name = person.firstName,
                    balance = person.balance,
                    onClick = {}
                )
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
