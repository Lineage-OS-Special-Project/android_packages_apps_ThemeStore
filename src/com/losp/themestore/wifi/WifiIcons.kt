/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.losp.themestore.wifi

import android.app.Application
import com.losp.themestore.R
import com.losp.themestore.overlay.DrawablePreview
import com.losp.themestore.overlay.OverlayPart
import com.losp.themestore.overlay.OverlayStyle
import com.losp.themestore.overlay.OverlayStyleActivity
import com.losp.themestore.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "wifi",
    catalog = "wifiicons",
    parts = listOf(OverlayPart("android.theme.customization.wifi_icon", "android")),
    preview = DrawablePreview((0..4).map { "ic_wifi_signal_$it" }),
    themeEngine = true,
    currentLabel = R.string.themestore_wifi_current,
    footer = R.string.themestore_wifi_footer,
)

class WifiIconsActivity : OverlayStyleActivity() {
    override val viewModelClass = WifiIconsViewModel::class.java
}

class WifiIconsViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
