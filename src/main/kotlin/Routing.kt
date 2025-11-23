package dev.sirtimme

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.principal
import io.ktor.server.html.respondHtml
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import kotlinx.html.ButtonType
import kotlinx.html.FormMethod
import kotlinx.html.InputType
import kotlinx.html.body
import kotlinx.html.button
import kotlinx.html.form
import kotlinx.html.id
import kotlinx.html.input
import kotlinx.html.p

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }
        get("/login") {
            call.respondHtml(HttpStatusCode.OK) {
                body {
                    form {
                        action = "/login?origin=${call.request.queryParameters["origin"]}"
                        method = FormMethod.post
                        input {
                            type = InputType.text
                            name = "username"
                            id = "username"
                        }
                        input {
                            type = InputType.password
                            name = "password"
                            id = "password"
                        }
                        button {
                            type = ButtonType.submit
                            p {
                                +"Log In"
                            }
                        }
                    }
                }
            }
        }
        authenticate("form-authentication") {
            post("/login") {
                val userPrincipal = call.principal<UserIdPrincipal>()!!
                call.sessions.set(UserSession(userPrincipal.name))
                call.respondRedirect(call.request.queryParameters["origin"]!!)
            }
        }
        authenticate("session-authentication") {
            get("/authenticated/{id}") {
                call.respondText("I am authenticated!")
            }
        }
    }
}
