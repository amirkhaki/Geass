package ir.amirkhaki.geass

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform