package com.oladahl.splitta.screens.add_person

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.oladahl.splitta.common.component.SplittaAppBar
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddPersonRoute() {
    AddPersonScreen()
}

@Composable
private fun AddPersonScreen() {
    Scaffold(
        topBar = { SplittaAppBar("Add person") }
    ) { innerPadding ->

    }
}

@Composable
@Preview
fun AddPersonScreenPreview() {
    SplittaTheme() {
        AddPersonScreen()
    }
}