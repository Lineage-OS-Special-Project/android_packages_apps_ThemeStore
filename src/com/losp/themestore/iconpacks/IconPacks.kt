/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.losp.themestore.iconpacks

import android.app.Application
import com.losp.themestore.R
import com.losp.themestore.overlay.DrawablePreview
import com.losp.themestore.overlay.OverlayPart
import com.losp.themestore.overlay.OverlayStyle
import com.losp.themestore.overlay.OverlayStyleActivity
import com.losp.themestore.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "iconpack",
    catalog = "iconpacks",
    parts = listOf(
        OverlayPart("android.theme.customization.icon_pack.android", "android"),
        OverlayPart("android.theme.customization.icon_pack.systemui", "com.android.systemui"),
    ),
    preview = DrawablePreview(
        listOf("ic_qs_bluetooth", "ic_qs_airplane", "ic_qs_flashlight", "ic_qs_dnd",
            "ic_qs_auto_rotate")
    ),
    themeEngine = false,
    currentLabel = R.string.themestore_iconpack_current,
    footer = R.string.themestore_iconpack_footer,
)

class IconPacksActivity : OverlayStyleActivity() {
    override val viewModelClass = IconPacksViewModel::class.java
}

class IconPacksViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
