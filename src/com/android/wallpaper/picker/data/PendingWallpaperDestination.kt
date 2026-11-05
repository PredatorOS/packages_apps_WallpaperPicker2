/*
 * Copyright (C) 2026 The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.wallpaper.picker.data

import com.android.wallpaper.model.Screen

/**
 * The screens the user said they are picking a wallpaper for, before browsing the wallpaper list.
 * The apply step starts with these ticked instead of both screens.
 */
object PendingWallpaperDestination {
    @Volatile var screens: Set<Screen>? = null
}
