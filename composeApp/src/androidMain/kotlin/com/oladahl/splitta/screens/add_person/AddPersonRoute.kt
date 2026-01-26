package com.oladahl.splitta.screens.add_person

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.LeadingIcon
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.common.component.SplittaButton
import com.oladahl.splitta.common.component.SplittaTextField
import com.oladahl.splitta.common.util.SingleEventEffect
import com.oladahl.splitta.common.util.value
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddPersonRoute(viewModel: AddPersonViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current
    SingleEventEffect(viewModel.event) { event ->
        when (event) {
            AddPersonEvent.OnPersonAdded -> {
                Toast.makeText(context, "On person added", Toast.LENGTH_SHORT).show()
            }
        }
    }

    AddPersonScreen(
        state = state,
        onAddPerson = {
            viewModel.handleOnAddOrUpdatePerson()
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddPersonScreen(
    state: AddPersonState,
    onAddPerson: () -> Unit
) {
    Scaffold(topBar = { SplittaAppBar("Add member") }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(Padding.medium)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(Padding.small),
                modifier = Modifier.weight(1f)
            ) {
                SplittaTextField(
                    state = state.firstName,
                    label = "First Name",
                    leadingIcon = LeadingIcon.Icon(R.drawable.person_24px),
                    errorMessage = state.firstNameError?.value,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                SplittaTextField(
                    state = state.lastName,
                    label = "Last Name",
                    leadingIcon = LeadingIcon.Empty,
                    errorMessage = state.lastNameError?.value,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                SplittaTextField(
                    state = state.balance,
                    label = "Starting Balance",
                    leadingIcon = LeadingIcon.Icon(R.drawable.account_balance_wallet_24px),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done,
                        keyboardType = KeyboardType.Number
                    ),
                    supportingText = "Optional",
                    modifier = Modifier.fillMaxWidth()
                )
            }

            SplittaButton(
                title = if (state.isEdit) "Save" else "Add",
                onClick = onAddPerson,
                trailingIcon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            if (state.isEdit) R.drawable.save_24px
                            else R.drawable.person_add_24px
                        ),
                        contentDescription = "Add"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
@Preview
fun AddPersonScreenPreview() {
    SplittaTheme() {
        AddPersonScreen(
            state = AddPersonState(),
            onAddPerson = {},
        )
    }
}