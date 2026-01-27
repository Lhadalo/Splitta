package com.oladahl.splitta.screens.overview

import androidx.annotation.DrawableRes
import com.oladahl.splitta.R

enum class ContextMenuOption(val title: String, @field:DrawableRes val leadingIcon: Int) {
    ADD_MEMBER("Add member", R.drawable.person_add_24px),
    CHANGE_CURRENCY("Change currency", R.drawable.outline_universal_currency_24),
    SETTINGS("Settings", R.drawable.outline_settings_24)
}