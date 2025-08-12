package org.zynetic.statusbarcheck

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform