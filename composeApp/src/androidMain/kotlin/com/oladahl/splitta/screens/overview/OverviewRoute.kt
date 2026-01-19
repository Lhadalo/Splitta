package com.oladahl.splitta.screens.overview

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.screens.overview.component.PersonOverviewItem
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun OverviewRoute(navigateToAddPerson: () -> Unit) {
    OverviewScreen(
        onFabClick = {
            navigateToAddPerson()
        }
    )
}

@Composable
private fun OverviewScreen(
    onFabClick: () -> Unit
) {
    Scaffold(
        topBar = { SplittaAppBar(title = "Overview", hasNavigation = false) },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onFabClick,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                    contentDescription = "Add new person"
                )
            }
        }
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
        OverviewScreen(
            onFabClick = {}
        )
    }
}
