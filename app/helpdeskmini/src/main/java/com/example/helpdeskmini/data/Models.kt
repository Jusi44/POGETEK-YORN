package com.example.helpdeskmini.data

data class Issue(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val creatorUsername: String = "",
    val status: String = "Pending",
    val resolution: String = ""
)

data class User(
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val isAdmin: Boolean = false
)

enum class Screen {
    LOGIN, REGISTER, HOME, REPORT_ISSUE, VIEW_REQUESTS, ADMIN_HOME, ADMIN_MANAGE_TICKETS, ADMIN_TICKET_EDIT, ADMIN_MANAGE_USERS
}
