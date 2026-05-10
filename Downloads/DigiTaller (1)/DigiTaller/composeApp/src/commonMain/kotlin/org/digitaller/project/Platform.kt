package org.digitaller.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform