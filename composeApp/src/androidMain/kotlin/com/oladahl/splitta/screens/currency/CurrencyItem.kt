package com.oladahl.splitta.screens.currency

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oladahl.splitta.R
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.theme.Padding
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CurrencyItem(
    currency: CurrencyUI,
    onClick: () -> Unit,
    isChecked: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Padding.mediumSmall),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                vertical = 8.dp,
                horizontal = 16.dp
            )
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(currency.flagIcon),
                contentDescription = "flag",
                modifier = Modifier
                    .size(36.dp)
                    .alpha(if (isChecked) .2f else 1f)
            )
            if (isChecked) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.outline_check_24),
                    contentDescription = "Check",
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Text(
            text = currency.country,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = currency.code,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
@Preview
fun CurrencyItemPreview() {
    SplittaTheme() {
        CurrencyItem(
            currency = CurrencyUI.forPreview(),
            onClick = {},
            isChecked = true
        )
    }
}
