package com.oladahl.splitta.util

expect object AppLogger {
    fun error(tag: String, message: String, throwable: Throwable? = null)
    fun info(tag: String, message: String)
    fun debug(tag: String, message: String)
    fun testHej(message: String)
}

