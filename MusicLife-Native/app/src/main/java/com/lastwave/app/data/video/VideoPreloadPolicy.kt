package com.lastwave.app.data.video

private const val PRELOAD_WINDOW_MS = 7L * 24 * 60 * 60 * 1000

/** Video preloading is disabled for Music Life builds to save data and CPU. */
internal fun shouldPreloadVideo(lastVideoUseMs: Long?, nowMs: Long, batterySaverOn: Boolean): Boolean = false
