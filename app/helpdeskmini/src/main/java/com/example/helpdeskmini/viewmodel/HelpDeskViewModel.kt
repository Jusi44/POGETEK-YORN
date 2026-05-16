package com.example.helpdeskmini.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.helpdeskmini.data.Issue
import com.example.helpdeskmini.data.Screen
import com.example.helpdeskmini.data.User
import com.example.helpdeskmini.repository.HelpDeskRepository

class HelpDeskViewModel(private val repository: HelpDeskRepository) : ViewModel() {
    var currentScreen by mutableStateOf(Screen.LOGIN)
    var currentUser by mutableStateOf<User?>(null)
    var selectedIssueId by mutableStateOf("")

    val users: List<User> get() = repository.getUsers()
    val issues: List<Issue> get() = repository.getIssues()

    fun login(username: String, password: String): Boolean {
        val user = repository.getUsers().find { it.username == username && it.password == password }
        return if (user != null) {
            currentUser = user
            currentScreen = if (user.isAdmin) Screen.ADMIN_HOME else Screen.HOME
            true
        } else {
            false
        }
    }

    fun register(email: String, username: String, password: String) {
        val newUser = User(email, username, password)
        repository.addUser(newUser)
        currentUser = newUser
        currentScreen = Screen.HOME
    }

    fun logout() {
        currentUser = null
        currentScreen = Screen.LOGIN
    }

    fun submitIssue(title: String, description: String) {
        val username = currentUser?.username ?: ""
        val newIssue = Issue(
            id = System.currentTimeMillis().toString(),
            title = title,
            description = description,
            category = "General",
            creatorUsername = username
        )
        repository.addIssue(newIssue)
        currentScreen = Screen.HOME
    }

    fun updateIssue(updatedIssue: Issue) {
        repository.updateIssue(updatedIssue)
        currentScreen = Screen.ADMIN_MANAGE_TICKETS
    }

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun selectIssue(id: String) {
        selectedIssueId = id
        currentScreen = Screen.ADMIN_TICKET_EDIT
    }
}
