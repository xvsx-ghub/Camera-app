package com.wiswm.cameraapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform