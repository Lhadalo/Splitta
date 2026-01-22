package com.oladahl.splitta.common.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.theme.Padding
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
        modifier = modifier,
        shape = RoundedCornerShape(4.dp)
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

@Preview
@Composable
private fun SplittaButtonPreview() {
    SplittaTheme() {
        SplittaButton(
            title = "Title",
            onClick = {},
        )
    }
}