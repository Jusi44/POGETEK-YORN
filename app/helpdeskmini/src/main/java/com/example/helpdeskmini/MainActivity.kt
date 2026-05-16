package com.example.helpdeskmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.helpdeskmini.data.Screen
import com.example.helpdeskmini.repository.SharedPrefsHelpDeskRepository
import com.example.helpdeskmini.ui.*
import com.example.helpdeskmini.viewmodel.HelpDeskViewModel
import com.example.helpdeskmini.viewmodel.HelpDeskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Manual DI for simplicity
        val repository = SharedPrefsHelpDeskRepository(applicationContext)
        val factory = HelpDeskViewModelFactory(repository)

        setContent {
            HelpDeskApp(factory)
        }
    }
}

@Composable
fun HelpDeskApp(factory: HelpDeskViewModelFactory) {
    val viewModel: HelpDeskViewModel = viewModel(factory = factory)

    MaterialTheme {
        Surface(color = SoftBlueBg, modifier = Modifier.fillMaxSize()) {
            when (viewModel.currentScreen) {
                Screen.LOGIN -> LoginScreen(
                    users = viewModel.users,
                    onLoginSuccess = { user -> viewModel.login(user.username, user.password) },
                    onNavigateToRegister = { viewModel.navigateTo(Screen.REGISTER) }
                )

                Screen.REGISTER -> RegisterScreen(
                    onRegisterSuccess = { user -> viewModel.register(user.email, user.username, user.password) },
                    onNavigateBack = { viewModel.navigateTo(Screen.LOGIN) }
                )

                Screen.HOME -> {
                    val currentUser = viewModel.currentUser
                    val myIssues = viewModel.issues.filter { it.creatorUsername == currentUser?.username }
                    HomeScreen(
                        username = currentUser?.username ?: "User",
                        issueCount = myIssues.size,
                        pendingCount = myIssues.count { it.status == "Pending" },
                        inProgressCount = myIssues.count { it.status == "In Progress" },
                        solvedCount = myIssues.count { it.status == "Solved" },
                        onLogout = { viewModel.logout() },
                        onNavigateToReport = { viewModel.navigateTo(Screen.REPORT_ISSUE) },
                        onNavigateToRequests = { viewModel.navigateTo(Screen.VIEW_REQUESTS) }
                    )
                }

                Screen.REPORT_ISSUE -> ReportIssueScreen(
                    onIssueSubmitted = { title, desc -> viewModel.submitIssue(title, desc) },
                    onNavigateBack = { viewModel.navigateTo(Screen.HOME) }
                )

                Screen.VIEW_REQUESTS -> {
                    val myIssues = viewModel.issues.filter { it.creatorUsername == viewModel.currentUser?.username }
                    ViewRequestsScreen(
                        issues = myIssues,
                        onNavigateBack = { viewModel.navigateTo(Screen.HOME) }
                    )
                }

                Screen.ADMIN_HOME -> {
                    val allIssues = viewModel.issues
                    AdminHomeScreen(
                        username = viewModel.currentUser?.username ?: "Admin",
                        pendingCount = allIssues.count { it.status == "Pending" },
                        inProgressCount = allIssues.count { it.status == "In Progress" },
                        solvedCount = allIssues.count { it.status == "Solved" },
                        onLogout = { viewModel.logout() },
                        onManageTickets = { viewModel.navigateTo(Screen.ADMIN_MANAGE_TICKETS) },
                        onManageUsers = { viewModel.navigateTo(Screen.ADMIN_MANAGE_USERS) }
                    )
                }

                Screen.ADMIN_MANAGE_TICKETS -> AdminManageTicketsScreen(
                    issues = viewModel.issues,
                    onIssueClick = { id -> viewModel.selectIssue(id) },
                    onNavigateBack = { viewModel.navigateTo(Screen.ADMIN_HOME) }
                )

                Screen.ADMIN_TICKET_EDIT -> {
                    val issue = viewModel.issues.find { it.id == viewModel.selectedIssueId }
                    issue?.let {
                        AdminTicketEditScreen(
                            issue = it,
                            onUpdate = { updatedIssue -> viewModel.updateIssue(updatedIssue) },
                            onNavigateBack = { viewModel.navigateTo(Screen.ADMIN_MANAGE_TICKETS) }
                        )
                    }
                }

                Screen.ADMIN_MANAGE_USERS -> AdminManageUsersScreen(
                    users = viewModel.users,
                    onNavigateBack = { viewModel.navigateTo(Screen.ADMIN_HOME) }
                )
            }
        }
    }
}
