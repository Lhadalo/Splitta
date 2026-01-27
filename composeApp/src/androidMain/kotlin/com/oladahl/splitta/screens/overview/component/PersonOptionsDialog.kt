package com.oladahl.splitta.screens.overview.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.SplittaCard
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme

enum class ButtonRole {
    EDIT, DELETE
}

@Composable
fun PersonOptionsDialog(
    onDismiss: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    Dialog(onDismissRequest = onDismiss) {
        SplittaCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(Padding.medium),
                modifier = Modifier.padding(Padding.medium)
            ) {
                Text(
                    text = "Options",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Column(verticalArrangement = Arrangement.spacedBy(Padding.mediumSmall)) {
                    DialogButton(
                        title = "Edit",
                        role = ButtonRole.EDIT,
                        onClick = onEditClick
                    )

                    DialogButton(
                        title = "Delete",
                        role = ButtonRole.DELETE,
                        onClick = onDeleteClick
                    )
                }
            }
        }
    }
}

@Composable
private fun DialogButton(
    title: String,
    role: ButtonRole,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = remember(role) {
        when (role) {
            ButtonRole.EDIT -> Color(0xFF0A2846)
            ButtonRole.DELETE -> Color(0xFF8A1111)
        }
    }
    val contentColor = remember(role) {
        when (role) {
            ButtonRole.EDIT -> Color(0xFFAAC4D7)
            ButtonRole.DELETE -> Color.White
        }
    }
    val iconRes = remember(role) {
        when (role) {
            ButtonRole.EDIT -> R.drawable.edit_24px
            ButtonRole.DELETE -> R.drawable.delete_forever_24px
        }
    }

    TextButton(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        modifier = modifier.height(56.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(iconRes),
                contentDescription = ""
            )
            Text(
                text = title,
                modifier = Modifier.padding(start = Padding.medium)
            )
        }
    }
}

@Preview
@Composable
private fun PersonOptionsDialogPreview() {
    SplittaTheme() {
        PersonOptionsDialog(
            onDismiss = {},
            onEditClick = {},
            onDeleteClick = {}
        )
    }
}