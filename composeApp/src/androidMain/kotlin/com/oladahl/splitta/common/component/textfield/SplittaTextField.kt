package com.oladahl.splitta.common.component.textfield

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oladahl.splitta.common.util.mapToDrawableResource
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.Spacing
import com.oladahl.splitta.theme.SplittaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SplittaTextField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    errorMessage: String? = null,
    autoFocus: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    trailingContent: @Composable (RowScope.() -> Unit) = {}
) {
    val interactionSource = remember { MutableInteractionSource() }
    val focusRequester = remember { FocusRequester() }
    val progress by animateProgressAsState(state)
    var isFocused by remember { mutableStateOf(false) }
    val borderColor by animateBorderColorAsState(
        isFocused = isFocused,
        hasError = errorMessage != null
    )

    LaunchedEffect(Unit) {
        if (autoFocus) {
            delay(500)
            focusRequester.requestFocus()
        }
    }

    BasicTextField(
        modifier = modifier
            .focusable(interactionSource = interactionSource)
            .focusRequester(focusRequester)
            .onFocusChanged { focusState ->
                isFocused = focusState.isFocused
            },
        state = state,
        textStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
        lineLimits = TextFieldLineLimits.SingleLine,
        keyboardOptions = keyboardOptions,
        decorator = { innerTextField ->
            Column {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f),
                    modifier = Modifier
                        .alpha(progress)
                        .offset(y = (-4).dp * progress)
                        .padding(start = Padding.small)
                )
                Surface(
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = borderColor
                    ),
                    tonalElevation = 0.dp,
                    shape = MaterialTheme.shapes.small,
                    color =
                        if (errorMessage != null) MaterialTheme.colorScheme.errorContainer
                        else MaterialTheme.colorScheme.surfaceContainerLowest,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(Spacing.defaultComponentHeight),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(Padding.medium)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            if (state.text.isEmpty()) {
                                Text(
                                    text = placeholder,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f),
                                )
                            }
                            innerTextField()
                        }
                        trailingContent()
                    }
                }
                AnimatedVisibility(errorMessage != null) {
                    Text(
                        text = errorMessage ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(start = Padding.small)
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun SplittaTextFieldPreview() {
    SplittaTheme() {
        SplittaTextField(
            state = rememberTextFieldState(""),
            placeholder = "Name",
            trailingContent = {
                Text(
                    text = "PLN",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Normal),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = .6f),
                )

                IconButton(onClick = {}) {
                    Image(
                        imageVector = ImageVector.vectorResource(CurrencyCode.PLN.flag.mapToDrawableResource()),
                        contentDescription = null,
                        modifier = Modifier.height(26.dp)
                    )
                }
            }
        )
    }
}