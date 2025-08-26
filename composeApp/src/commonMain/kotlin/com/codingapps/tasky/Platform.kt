package com.codingapps.tasky

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform