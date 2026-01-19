package com.oladahl.splitta.common.component

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import com.oladahl.splitta.R
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplittaAppBar(
    title: String,
    hasNavigation: Boolean = true,
    onNavigationClick: (() -> Unit)? = null
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
        },
        navigationIcon = {
            if (hasNavigation) {
                val dispatcher = LocalOnBackPressedDispatcherOwner.current
                IconButton(
                    onClick = {
                        onNavigationClick?.invoke()
                            ?: dispatcher?.onBackPressedDispatcher?.onBackPressed()
                    }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                        contentDescription = "Navigate back"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}

@Composable
@Preview
fun SplittaAppBarPreview() {
    SplittaTheme {
        SplittaAppBar(
            title = "Overview"
        )
    }
}
