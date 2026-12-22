/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.losp.themestore.signal

import android.app.Application
import com.losp.themestore.R
import com.losp.themestore.overlay.DrawablePreview
import com.losp.themestore.overlay.OverlayPart
import com.losp.themestore.overlay.OverlayStyle
import com.losp.themestore.overlay.OverlayStyleActivity
import com.losp.themestore.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "signal",
    catalog = "signalicons",
    parts = listOf(OverlayPart("android.theme.customization.signal_icon", "android")),
    preview = DrawablePreview((0..4).map { "ic_signal_cellular_${it}_4_bar" }),
    themeEngine = true,
    currentLabel = R.string.themestore_signal_current,
    footer = R.string.themestore_signal_footer,
)

class SignalIconsActivity : OverlayStyleActivity() {
    override val viewModelClass = SignalIconsViewModel::class.java
}

class SignalIconsViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
