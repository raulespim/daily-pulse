package com.raulespim.dailypulse

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform