package com.oladahl.splitta.screens.add_expense

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.common.component.SplittaTextField
import com.oladahl.splitta.common.component.SplittaAppBar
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
    Scaffold(
        topBar = {
            SplittaAppBar(
                title = "Add expense",
                hasNavigation = true
            )
        }
    ) { systemPadding ->
        Column(modifier = Modifier.padding(systemPadding)) {
            SplittaTextField(
                state = rememberTextFieldState(""),
                placeholder = "Name",
                errorMessage = "This is an error",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Padding.medium)
            )
            Spacer(modifier = Modifier.height(Padding.small))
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
                    .padding(horizontal = Padding.medium)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun AddExpenseScreenPreview() {
    SplittaTheme {
        AddExpenseScreen()
    }
}
