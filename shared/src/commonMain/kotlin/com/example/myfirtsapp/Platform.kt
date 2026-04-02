package com.example.myfirtsapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform