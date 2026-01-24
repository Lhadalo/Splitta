package com.oladahl.splitta.screens.overview.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.R
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme

@Composable
fun ProfileItem(
    name: String,
    balance: Double,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(Padding.medium)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.person_24px),
                contentDescription = "Person",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .padding(end = Padding.medium)
                    .size(64.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                    .padding(Padding.medium)
            )
            Column {
                Text(
                    text = "$name (You)",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "$balance kr",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileItemPreview() {
    SplittaTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProfileItem(
                name = "Ola Dahl",
                balance = 1000.0,
                onClick = {}
            )
        }
    }
}