package com.oladahl.splitta.common.extension

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import com.oladahl.splitta.common.component.SplittaHorizontalDivider
import com.oladahl.splitta.common.component.Thickness

fun <T> LazyListScope.itemsWithDivider(
    items: List<T>,
    key: ((T) -> Any)? = null,
    topDivider: @Composable () -> Unit = { SplittaHorizontalDivider(thickness = Thickness.Thick) },
    normalDivider: @Composable () -> Unit = { SplittaHorizontalDivider() },
    bottomDivider: @Composable () -> Unit = { SplittaHorizontalDivider(thickness = Thickness.ExtraThick) },
    itemContent: @Composable (item: T) -> Unit
) = itemsIndexed(
    items = items,
    key = { index, item ->
        if (key == null) index else key(item)
    }
) { index, item ->
    if (index == 0) {
        topDivider()
    }
    itemContent(item)
    if (index < items.lastIndex) {
        normalDivider()
    } else {
        bottomDivider()
    }
}