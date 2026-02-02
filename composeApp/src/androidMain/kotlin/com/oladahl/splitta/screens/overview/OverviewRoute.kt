package com.oladahl.splitta.screens.overview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.extension.itemsWithDivider
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.screens.currency.CurrenciesBottomSheet
import com.oladahl.splitta.screens.currency.CurrenciesViewModel
import com.oladahl.splitta.screens.overview.component.PersonOptionsDialog
import com.oladahl.splitta.screens.overview.component.PersonOverviewItem
import com.oladahl.splitta.screens.overview.component.ProfileItem
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewRoute(viewModel: OverviewViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val currenciesViewModel = koinViewModel<CurrenciesViewModel>()
    val currencyState by currenciesViewModel.state.collectAsStateWithLifecycle()

    CurrenciesBottomSheet(
        isVisible = state.isPresentingCurrencies,
        state = currencyState,
        selectedCurrencyCode = currencyState.selectedCurrencyCode,
        onDismissRequest = { viewModel.handleAction(OverviewScreenAction.OnDismissRequest) },
        onCurrencySelected = {
            currenciesViewModel.selectCurrency(it)
        }
    )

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OverviewScreen(
    state: OverviewState,
    onAction: (OverviewScreenAction) -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        topBar = {
            SplittaAppBar(
                title = "Overview",
                hasNavigation = false,
                scrollBehavior = scrollBehavior,
                actions = {
                    FilledIconButton(
                        onClick = { onAction(OverviewScreenAction.OnContextMenuClick) },
                        colors = IconButtonDefaults.filledIconButtonColors(MaterialTheme.colorScheme.surfaceContainerHighest)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.outline_more_vert_24),
                            contentDescription = "More"
                        )
                    }
                    DropdownMenu(
                        expanded = state.isPresentingContextMenu,
                        shape = MaterialTheme.shapes.small,
                        offset = DpOffset(x = (-10).dp, y = 0.dp),
                        onDismissRequest = { onAction(OverviewScreenAction.OnDismissRequest) },
                        modifier = Modifier.defaultMinSize(200.dp)
                    ) {
                        ContextMenuOption.entries.forEach { entry ->
                            DropdownMenuItem(
                                text = { Text(entry.title) },
                                leadingIcon = {
                                    Icon(
                                        ImageVector.vectorResource(entry.leadingIcon),
                                        contentDescription = entry.title
                                    )
                                },
                                onClick = {
                                    onAction(
                                        OverviewScreenAction.OnContextMenuOptionClick(
                                            entry
                                        )
                                    )
                                }
                            )
                        }
                    }
                }
            )
        },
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
                contentPadding = PaddingValues(
                    top = innerPadding.calculateTopPadding() + Padding.medium,
                    bottom = innerPadding.calculateBottomPadding()
                ),
                modifier = Modifier
                    .fillMaxSize()
                    .nestedScroll(scrollBehavior.nestedScrollConnection)
            ) {
                if (state.currentUser != null) {
                    item {
                        ProfileItem(
                            name = state.currentUser.fullName,
                            balance = state.currentUser.balance,
                            onClick = {},
                            modifier = Modifier
                                .padding(horizontal = Padding.medium)
                                .padding(bottom = Padding.medium)
                        )
                    }
                }

                itemsWithDivider(
                    items = state.users,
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

            if (state.users.isEmpty()) {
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
                currentUser = Person.forPreview(),
                users = Person.forPreviews()
            ),
            onAction = {}
        )
    }
}
