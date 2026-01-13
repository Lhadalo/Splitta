package com.oladahl.splitta

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform