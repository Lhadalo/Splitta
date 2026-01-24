@file:OptIn(ExperimentalMaterial3Api::class)

package com.oladahl.splitta.common.component

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import com.oladahl.splitta.R
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SplittaAppBar(
    title: String,
    hasNavigation: Boolean = true,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    onNavigationClick: (() -> Unit)? = null
) {
    MediumTopAppBar(
        title = {
            Text(
                text = title,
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
        scrollBehavior = scrollBehavior,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
//            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
//            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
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
