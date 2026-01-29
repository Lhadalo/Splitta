package com.oladahl.splitta.screens.add_expense

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.component.SplittaButton
import com.oladahl.splitta.common.component.SplittaCard
import com.oladahl.splitta.common.component.SplittaHorizontalDivider
import com.oladahl.splitta.common.component.SplittaTextField
import com.oladahl.splitta.common.util.mapToDrawableResource
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddExpenseRoute() {
    AddExpenseScreen()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddExpenseScreen() {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        topBar = {
            SplittaAppBar(
                title = "Add expense",
                hasNavigation = true,
                scrollBehavior = scrollBehavior
            )
        }
    ) { systemPadding ->
        Column(
            modifier = Modifier
                .padding(systemPadding)
                .padding(horizontal = Padding.medium)
                .padding(bottom = Padding.medium)
        ) {
            Column(
                modifier = Modifier
                    .nestedScroll(scrollBehavior.nestedScrollConnection)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = Padding.medium)
                    .weight(1f)
            ) {
                SplittaTextField(
                    state = rememberTextFieldState(""),
                    placeholder = "Title",
                    modifier = Modifier
                        .fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(Padding.tiny))
                SplittaTextField(
                    state = rememberTextFieldState(""),
                    placeholder = "Amount",
                    trailingContent = {
                        Text(
                            text = "SEK",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Normal),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f),
                        )
                        IconButton(onClick = {}, shape = CircleShape) {
                            Image(
                                imageVector = ImageVector.vectorResource(CurrencyCode.SEK.flag.mapToDrawableResource()),
                                contentDescription = null,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(Padding.large))
                SplittaCard(shape = MaterialTheme.shapes.small) {
                    ExpenseRowItem(
                        title = "By",
                        value = "Ola Dahl",
                        onClick = {}
                    )
                    SplittaHorizontalDivider()
                    ExpenseRowItem(
                        title = "For",
                        value = "3 persons",
                        onClick = {}
                    )
                }
            }
            SplittaButton(
                title = "Add expense",
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ExpenseRowItem(
    title: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(Padding.medium)
            .height(32.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f),
            modifier = Modifier.padding(horizontal = Padding.small)
        )
        Icon(
            imageVector = ImageVector.vectorResource(id = com.oladahl.splitta.R.drawable.outline_chevron_right_24),
            contentDescription = null
        )
    }
}

@Composable
@Preview(showBackground = true)
fun AddExpenseScreenPreview() {
    SplittaTheme {
        AddExpenseScreen()
    }
}
