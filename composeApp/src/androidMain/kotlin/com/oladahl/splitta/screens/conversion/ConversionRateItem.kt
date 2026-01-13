package com.oladahl.splitta.screens.conversion

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.oladahl.splitta.R
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.theme.SplittaTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ConversionRateItem(
    code: CurrencyCode,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.afghanistan),
            contentDescription = "flag",
            modifier = Modifier.size(46.dp)
        )
        Text(
            text = code.country,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = code.name,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
@Preview
fun ConversionRateItemPreview() {
    SplittaTheme() {
        ConversionRateItem(
            code = CurrencyCode.AFN
        )
    }
}
