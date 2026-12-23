package com.tallykmp.app.data

import android.content.Context
import com.tallykmp.app.platform.AndroidContextHolder

private class AndroidKeyValueStorage(
    context: Context,
) : KeyValueStorage {
    private val prefs = context.getSharedPreferences("tally_kmp_prefs", Context.MODE_PRIVATE)

    override fun getString(key: String): String? = prefs.getString(key, null)

    override fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }
}

actual fun createPlatformStorage(): KeyValueStorage =
    AndroidKeyValueStorage(AndroidContextHolder.appContext)
