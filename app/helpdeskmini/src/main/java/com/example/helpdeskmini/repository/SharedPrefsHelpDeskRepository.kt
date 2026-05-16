package com.example.helpdeskmini.repository

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import com.example.helpdeskmini.data.Issue
import com.example.helpdeskmini.data.User
import org.json.JSONArray
import org.json.JSONObject

class SharedPrefsHelpDeskRepository(context: Context) : HelpDeskRepository {
    private val prefs = context.getSharedPreferences("helpdesk_data", Context.MODE_PRIVATE)

    private val _users = mutableStateListOf<User>().apply { addAll(loadUsers()) }
    private val _issues = mutableStateListOf<Issue>().apply { addAll(loadIssues()) }

    override fun getUsers(): List<User> = _users

    override fun addUser(user: User) {
        _users.add(user)
        saveUsers()
    }

    override fun getIssues(): List<Issue> = _issues

    override fun addIssue(issue: Issue) {
        _issues.add(issue)
        saveIssues()
    }

    override fun updateIssue(issue: Issue) {
        val index = _issues.indexOfFirst { it.id == issue.id }
        if (index != -1) {
            _issues[index] = issue
            saveIssues()
        }
    }

    private fun loadUsers(): List<User> {
        val json = prefs.getString("users", null)
            ?: return listOf(
                User("admin@helpdesk.com", "administrator", "admin", true),
                User("user@helpdesk.com", "user", "user", false)
            )
        return try {
            val arr = JSONArray(json)
            List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                User(
                    email = obj.getString("email"),
                    username = obj.getString("username"),
                    password = obj.getString("password"),
                    isAdmin = obj.getBoolean("isAdmin")
                )
            }
        } catch (e: Exception) {
            listOf(
                User("admin@helpdesk.com", "administrator", "admin", true),
                User("user@helpdesk.com", "user", "user", false)
            )
        }
    }

    private fun loadIssues(): List<Issue> {
        val json = prefs.getString("issues", null) ?: return emptyList()
        return try {
            val arr = JSONArray(json)
            List(arr.length()) { i ->
                val obj = arr.getJSONObject(i)
                Issue(
                    id = obj.getString("id"),
                    title = obj.getString("title"),
                    description = obj.getString("description"),
                    category = obj.getString("category"),
                    creatorUsername = obj.getString("creatorUsername"),
                    status = obj.getString("status"),
                    resolution = obj.getString("resolution")
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveUsers() {
        val arr = JSONArray()
        _users.forEach { user ->
            arr.put(JSONObject().apply {
                put("email", user.email)
                put("username", user.username)
                put("password", user.password)
                put("isAdmin", user.isAdmin)
            })
        }
        prefs.edit().putString("users", arr.toString()).apply()
    }

    private fun saveIssues() {
        val arr = JSONArray()
        _issues.forEach { issue ->
            arr.put(JSONObject().apply {
                put("id", issue.id)
                put("title", issue.title)
                put("description", issue.description)
                put("category", issue.category)
                put("creatorUsername", issue.creatorUsername)
                put("status", issue.status)
                put("resolution", issue.resolution)
            })
        }
        prefs.edit().putString("issues", arr.toString()).apply()
    }
}
