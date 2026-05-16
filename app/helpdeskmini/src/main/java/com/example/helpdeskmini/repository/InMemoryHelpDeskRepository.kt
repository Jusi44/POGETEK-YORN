package com.example.helpdeskmini.repository

import androidx.compose.runtime.mutableStateListOf
import com.example.helpdeskmini.data.Issue
import com.example.helpdeskmini.data.User

class InMemoryHelpDeskRepository : HelpDeskRepository {
    private val _users = mutableStateListOf(
        User("admin@helpdesk.com", "administrator", "admin", true),
        User("user@helpdesk.com", "user", "user", false)
    )
    
    private val _issues = mutableStateListOf<Issue>()

    override fun getUsers(): List<User> = _users

    override fun addUser(user: User) {
        _users.add(user)
    }

    override fun getIssues(): List<Issue> = _issues

    override fun addIssue(issue: Issue) {
        _issues.add(issue)
    }

    override fun updateIssue(issue: Issue) {
        val index = _issues.indexOfFirst { it.id == issue.id }
        if (index != -1) {
            _issues[index] = issue
        }
    }
}
