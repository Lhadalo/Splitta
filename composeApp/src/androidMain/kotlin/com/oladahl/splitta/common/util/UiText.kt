package com.oladahl.splitta.common.util

import android.content.Context
import android.content.res.Resources
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

sealed interface UiText {
    /**
     * Represents an empty value
     */
    data object Empty : UiText

    /**
     * Represents the string as a plain String value
     */
    data class Value(val value: String) : UiText

    /**
     * Represents the string as a string resource id
     */
    data class Resource(@field:StringRes val resId: Int) : UiText

    /**
     */
    data class ResourceArgs(@field:StringRes val resId: Int, val formatArgs: Array<Any>) : UiText {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as ResourceArgs

            if (resId != other.resId) return false
            if (!formatArgs.contentEquals(other.formatArgs)) return false

            return true
        }

        override fun hashCode(): Int {
            var result = resId
            result = 31 * result + formatArgs.contentHashCode()
            return result
        }
    }
}

val UiText.value: String
    @Composable
    get() = when (this) {
        is UiText.Value -> value
        is UiText.Resource -> stringResource(resId)
        is UiText.ResourceArgs -> stringResource(resId, *formatArgs)
        UiText.Empty -> ""
    }

fun UiText.valueFromContext(context: Context) = fromResources(context.resources)

private fun UiText.fromResources(resources: Resources) = when (this) {
    is UiText.Value -> value
    is UiText.Resource -> resources.getString(resId)
    is UiText.ResourceArgs -> resources.getString(resId, *formatArgs)
    UiText.Empty -> ""
}