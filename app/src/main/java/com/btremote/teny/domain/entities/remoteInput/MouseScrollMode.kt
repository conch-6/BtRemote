package com.btremote.teny.domain.entities.remoteInput

import androidx.annotation.StringRes
import com.btremote.teny.R

/**
 * How the on-screen scroll strip translates touch into mouse wheel reports.
 *
 * SMOOTH uses a wheel touchpad: vertical swiping glides continuously.
 * BUTTON restores the original pair of holdable up/down buttons, which fire
 * one wheel count at a fixed interval while held.
 */
enum class MouseScrollMode(@param:StringRes val label: Int) {
    SMOOTH(R.string.mouse_scroll_mode_smooth),
    BUTTON(R.string.mouse_scroll_mode_button)
}
