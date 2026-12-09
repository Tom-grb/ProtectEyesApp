package com.example.eyerest

import android.content.Context

object SettingsStore {
    private const val PREFS = "settings"
    private const val KEY_THRESHOLD = "threshold"
    private const val KEY_ENABLED = "enabled"

    private fun p(ctx: Context) =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun threshold(ctx: Context) = p(ctx).getInt(KEY_THRESHOLD, 30)
    fun enabled(ctx: Context) = p(ctx).getBoolean(KEY_ENABLED, false)

    fun saveThreshold(ctx: Context, t: Int) {
        p(ctx).edit().putInt(KEY_THRESHOLD, t).apply()
    }

    fun setEnabled(ctx: Context, e: Boolean) {
        p(ctx).edit().putBoolean(KEY_ENABLED, e).apply()
    }
}
