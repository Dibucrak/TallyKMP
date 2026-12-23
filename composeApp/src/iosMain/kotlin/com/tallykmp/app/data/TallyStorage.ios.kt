package com.tallykmp.app.data

import platform.Foundation.NSUserDefaults

private class IosKeyValueStorage : KeyValueStorage {
    private val defaults = NSUserDefaults.standardUserDefaults

    override fun getString(key: String): String? = defaults.stringForKey(key)

    override fun putString(key: String, value: String) {
        defaults.setObject(value, forKey = key)
    }
}

actual fun createPlatformStorage(): KeyValueStorage = IosKeyValueStorage()
