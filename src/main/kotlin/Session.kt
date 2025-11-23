package dev.sirtimme

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.sessions.SessionStorageMemory
import io.ktor.server.sessions.Sessions
import io.ktor.server.sessions.cookie

fun Application.configureSession() {
    install(Sessions) {
        cookie<UserSession>("user-session", SessionStorageMemory()) {
            cookie.path = "/"
            cookie.httpOnly = true
            cookie.secure = true
        }
    }
}
