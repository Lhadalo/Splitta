package com.oladahl.splitta.screens.overview.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun PersonOverviewItem(
    name: String,
    balance: Double,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
            .background(MaterialTheme.colorScheme.surfaceBright)
            .padding(Padding.medium)

    ) {
        // Name
        Text(text = name)

        // Balance
        Text(
            text = balance.toString(), // TODO: Need to format according to currency
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
@Preview
fun PersonOverviewItemPreview() {
    SplittaTheme() {
        PersonOverviewItem(
            name = "Karl-Johan Klang",
            balance = 1166.65,
            onClick = {},
            onLongClick = {}
        )
    }
}
