package com.oladahl.splitta.common.component.textfield

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme

@Immutable
sealed interface LeadingIcon {
    data object Gone : LeadingIcon
    data object Empty : LeadingIcon
    data class Icon(@field:DrawableRes val iconId: Int) : LeadingIcon
}

@Composable
fun SplittaTextFieldOld(
    state: TextFieldState,
    label: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    leadingIcon: LeadingIcon = LeadingIcon.Gone,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    errorMessage: String? = null
) {
    Row(modifier = modifier) {
        if (leadingIcon !is LeadingIcon.Gone) {
            Box(
                modifier = Modifier
                    .padding(
                        top = Padding.small + 4.dp,
                        end = Padding.medium
                    )
                    .size(28.dp)
            ) {
                if (leadingIcon is LeadingIcon.Icon) {
                    Icon(
                        imageVector = ImageVector.vectorResource(leadingIcon.iconId),
                        contentDescription = "Person Icon"
                    )
                }
            }
        }
        OutlinedTextField(
            state = state,
            label = { Text(label) },
            lineLimits = TextFieldLineLimits.SingleLine,
            isError = errorMessage != null,
            supportingText = {
                if (errorMessage != null) {
                    Text(errorMessage)
                } else if (supportingText != null) {
                    Text(supportingText)
                }
            },
            keyboardOptions = keyboardOptions,
            modifier = Modifier.fillMaxWidth()
        )
    }

}

@Preview
@Composable
private fun SplittaTextFieldOldPreview() {
    SplittaTheme() {
        SplittaTextFieldOld(
            state = TextFieldState(),
            label = "Namn",
        )
    }
}