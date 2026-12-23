package com.tallykmp.app.data

interface KeyValueStorage {
    fun getString(key: String): String?
    fun putString(key: String, value: String)
}

expect fun createPlatformStorage(): KeyValueStorage
