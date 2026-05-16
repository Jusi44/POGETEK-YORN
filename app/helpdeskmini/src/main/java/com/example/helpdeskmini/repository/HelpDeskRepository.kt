package com.example.helpdeskmini.repository

import com.example.helpdeskmini.data.Issue
import com.example.helpdeskmini.data.User

interface HelpDeskRepository {
    fun getUsers(): List<User>
    fun addUser(user: User)
    fun getIssues(): List<Issue>
    fun addIssue(issue: Issue)
    fun updateIssue(issue: Issue)
}
