package com.oladahl.splitta.screens.overview.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.R
import com.oladahl.splitta.common.component.AnimatedBottomSheet
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme

enum class AddOption {
    NEW_EXPENSE,
    NEW_PAYMENT,
    NEW_MEMBER
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddOptionBottomSheet(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    onOptionClick: (AddOption) -> Unit
) {
    AnimatedBottomSheet(isVisible = isPresented, onDismissRequest = onDismissRequest) {
        AddOptionBottomSheetContent(
            onOptionClick = onOptionClick
        )
    }
}

@Composable
private fun AddOptionBottomSheetContent(onOptionClick: (AddOption) -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Padding.medium),
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = Padding.medium,
                horizontal = Padding.small
            )
    ) {
        BottomSheetOption(
            title = "New expense",
            subtitle = "Add purchase made for the group",
            iconRes = R.drawable.add_shopping_cart_24px,
            onClick = { onOptionClick(AddOption.NEW_EXPENSE) }
        )
        BottomSheetOption(
            title = "New payment",
            subtitle = "Add payment within the group",
            iconRes = R.drawable.send_money_24px,
            onClick = { onOptionClick(AddOption.NEW_PAYMENT) }
        )
        BottomSheetOption(
            title = "New member",
            subtitle = "Someone to split the costs with",
            iconRes = R.drawable.person_add_24px,
            onClick = { onOptionClick(AddOption.NEW_MEMBER) }
        )
    }
}

@Composable
private fun BottomSheetOption(
    title: String,
    subtitle: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .padding(vertical = Padding.small)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .padding(horizontal = Padding.mediumSmall)
                .size(56.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
                .padding(vertical = Padding.medium)
        )

        Column() {
            Text(title)
            Text(subtitle)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddOptionBottomSheetPreview() {
    SplittaTheme() {
        AddOptionBottomSheetContent(
            onOptionClick = {}
        )
    }
}