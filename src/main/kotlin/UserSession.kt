package dev.sirtimme

import kotlinx.serialization.Serializable

@Serializable
data class UserSession(val userName: String)