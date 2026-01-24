package com.oladahl.splitta.screens.overview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.screens.overview.component.PersonOptionsDialog
import com.oladahl.splitta.screens.overview.component.PersonOverviewItem
import com.oladahl.splitta.screens.overview.component.ProfileItem
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@Composable
fun OverviewRoute(viewModel: OverviewViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (state.isPresentingEditPerson) {
        PersonOptionsDialog(
            onDismiss = { viewModel.handleAction(OverviewScreenAction.OnDismissRequest) },
            onEditClick = { viewModel.handleAction(OverviewScreenAction.OnPersonEdit) },
            onDeleteClick = { viewModel.handleAction(OverviewScreenAction.OnPersonDelete) }
        )
    }

    OverviewScreen(
        state = state,
        onAction = viewModel::handleAction
    )
}

@Composable
private fun OverviewScreen(
    state: OverviewState,
    onAction: (OverviewScreenAction) -> Unit
) {
    Scaffold(
        topBar = { SplittaAppBar(title = "Overview", hasNavigation = false) },
        snackbarHost = {
            SnackbarHost(hostState = state.snackbarHostState)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAction(OverviewScreenAction.OnFabClick) },
                shape = CircleShape
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                    contentDescription = "Add new person"
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )
            ) {
                if (state.profile != null) {
                    item {
                        ProfileItem(
                            name = state.profile.fullName,
                            balance = state.profile.balance,
                            onClick = {},
                            modifier = Modifier.padding(Padding.medium)
                        )
                    }
                }

                itemsWithDivider(
                    items = state.persons,
                    key = { it.id }
                ) { person ->
                    PersonOverviewItem(
                        name = person.fullName,
                        balance = person.balance,
                        onClick = {
                            onAction(OverviewScreenAction.OnPersonClick(person))
                        },
                        onLongClick = {
                            onAction(OverviewScreenAction.OnPersonLongClick(person))
                        }
                    )
                }
            }

            if (state.persons.isEmpty()) {
                Text(text = "No persons, please add a new member.")
            }
        }
    }
}

@Composable
@Preview
fun OverviewScreenPreview() {
    SplittaTheme() {
        OverviewScreen(
            state = OverviewState(
                profile = Person.forPreview(),
                persons = Person.forPreviews()
            ),
            onAction = {}
        )
    }
}
