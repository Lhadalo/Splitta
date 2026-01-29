package com.oladahl.splitta.common.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.Spacing
import com.oladahl.splitta.theme.SplittaTheme

@Composable
fun SplittaButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingIcon: @Composable () -> Unit = {}
) {
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.small,
        modifier = modifier.height(Spacing.defaultComponentHeight)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Padding.mediumSmall)
        ) {
            Text(text = title)
            trailingIcon()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SplittaButtonPreview() {
    SplittaTheme() {
        SplittaButton(
            title = "Title",
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}