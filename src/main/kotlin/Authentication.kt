package dev.sirtimme

import io.ktor.http.encodeURLParameter
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.auth.form
import io.ktor.server.auth.session
import io.ktor.server.request.uri
import io.ktor.server.response.respondRedirect

fun Application.configureAuthentication() {
    install(Authentication) {
        form(name = "form-authentication") {
            userParamName = "username"
            passwordParamName = "password"
            validate { credentials ->
                if (credentials.name == "admin" && credentials.password == "admin") {
                    UserIdPrincipal(credentials.name)
                } else {
                    null
                }
            }
        }
        session<UserSession>("session-authentication") {
            validate { session ->
                session
            }
            challenge {
                call.respondRedirect("/login?origin=${call.request.uri.encodeURLParameter(true)}")
            }
        }
    }
}
