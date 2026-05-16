package com.example.helpdeskmini.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.helpdeskmini.*
import com.example.helpdeskmini.data.*

@Composable
fun LoginScreen(
    users: List<User>,
    onLoginSuccess: (User) -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var usernameInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(MainGradient)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.Build, "Logo", tint = Color.White, modifier = Modifier.size(64.dp).padding(bottom = 16.dp))
            Text("HelpDesk Mini", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text("Support at your fingertips", fontSize = 14.sp, color = SoftBlueBg.copy(alpha = 0.7f), modifier = Modifier.padding(bottom = 40.dp))

            Card(
                modifier = Modifier.fillMaxWidth().shadow(24.dp, RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Welcome Back", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.padding(bottom = 24.dp))
                    OutlinedTextField(
                        value = usernameInput, onValueChange = { usernameInput = it },
                        label = { Text("Username") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentBlue, focusedLabelColor = AccentBlue)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = passwordInput, onValueChange = { passwordInput = it },
                        label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(), singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentBlue, focusedLabelColor = AccentBlue)
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(
                        onClick = {
                            val user = users.find { it.username == usernameInput && it.password == passwordInput }
                            if (user != null) onLoginSuccess(user) else message = "Invalid credentials"
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Log In", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                    
                    TextButton(onClick = onNavigateToRegister, modifier = Modifier.padding(top = 8.dp)) {
                        Text("Create new account", color = PrimaryBlue, fontWeight = FontWeight.Medium)
                    }

                    if (message.isNotEmpty()) {
                        Text(message, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun RegisterScreen(onRegisterSuccess: (User) -> Unit, onNavigateBack: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(MainGradient)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Join Us", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, modifier = Modifier.padding(bottom = 40.dp))

            Card(
                modifier = Modifier.fillMaxWidth().shadow(24.dp, RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    OutlinedTextField(
                        value = email, onValueChange = { email = it }, label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentBlue)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = username, onValueChange = { username = it }, label = { Text("Username") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentBlue)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = password, onValueChange = { password = it }, label = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AccentBlue)
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(
                        onClick = {
                            if (email.isNotEmpty() && username.isNotEmpty() && password.isNotEmpty()) {
                                onRegisterSuccess(User(email, username, password))
                            } else {
                                message = "All fields are required"
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Register", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                    TextButton(onClick = onNavigateBack, modifier = Modifier.padding(top = 8.dp)) {
                        Text("Back to Login", color = PrimaryBlue)
                    }
                    if (message.isNotEmpty()) {
                        Text(message, color = Color.Red, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    username: String,
    issueCount: Int,
    pendingCount: Int,
    inProgressCount: Int,
    solvedCount: Int,
    onLogout: () -> Unit,
    onNavigateToReport: () -> Unit,
    onNavigateToRequests: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        HomeHeader(username)
        Column(modifier = Modifier.padding(24.dp)) {
            Text("What would you like to do?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.padding(bottom = 16.dp))
            MenuCard("Report New Issue", Icons.Default.Add, AccentBlue, "Get help for technical problems", onNavigateToReport)
            MenuCard("My Requests", Icons.AutoMirrored.Filled.List, PrimaryBlue, "$issueCount tickets submitted", onNavigateToRequests)
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Ticket Status", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.padding(bottom = 12.dp))
            BottomStatus(pendingCount, inProgressCount, solvedCount)

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEE2E2), contentColor = Color(0xFFDC2626)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text("Logout", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AdminHomeScreen(
    username: String,
    pendingCount: Int,
    inProgressCount: Int,
    solvedCount: Int,
    onLogout: () -> Unit,
    onManageTickets: () -> Unit,
    onManageUsers: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        HomeHeader("$username (Admin)")
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Admin Controls", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.padding(bottom = 16.dp))
            MenuCard("Manage All Tickets", Icons.Default.Email, PrimaryBlue, "Resolve user issues", onManageTickets)
            MenuCard("Registered Users", Icons.Default.Person, AccentBlue, "View account database", onManageUsers)
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Global Statistics", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.padding(bottom = 12.dp))
            BottomStatus(pendingCount, inProgressCount, solvedCount)

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEE2E2), contentColor = Color(0xFFDC2626)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, null)
                Spacer(Modifier.width(8.dp))
                Text("Sign Out", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AdminManageUsersScreen(users: List<User>, onNavigateBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTopBar("Registered Users", onNavigateBack)
        LazyColumn(contentPadding = PaddingValues(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(users) { user ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(CircleShape).background(if (user.isAdmin) PrimaryBlue else SoftBlueBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(user.username.take(1).uppercase(), color = if (user.isAdmin) Color.White else PrimaryBlue, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(user.username, fontWeight = FontWeight.Bold, color = PrimaryBlue)
                            Text(user.email, fontSize = 12.sp, color = Color.Gray)
                        }
                        if (user.isAdmin) {
                            Spacer(Modifier.weight(1f))
                            Badge(containerColor = AccentBlue.copy(alpha = 0.1f), contentColor = AccentBlue) { Text("ADMIN", fontSize = 10.sp, modifier = Modifier.padding(4.dp)) }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTicketEditScreen(issue: Issue, onUpdate: (Issue) -> Unit, onNavigateBack: () -> Unit) {
    var status by remember { mutableStateOf(issue.status) }
    var resolution by remember { mutableStateOf(issue.resolution) }

    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTopBar("Review Ticket", onNavigateBack)
        Column(modifier = Modifier.padding(24.dp).verticalScroll(rememberScrollState())) {
            Text("Issue Title", fontSize = 12.sp, color = AccentBlue, fontWeight = FontWeight.Bold)
            Text(issue.title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("User Description", fontSize = 12.sp, color = AccentBlue, fontWeight = FontWeight.Bold)
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                border = androidx.compose.foundation.BorderStroke(1.dp, SoftBlueBg)
            ) { Text(issue.description, modifier = Modifier.padding(16.dp), color = Color.DarkGray) }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Status Update", fontWeight = FontWeight.Bold, color = PrimaryBlue)
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Pending", "In Progress", "Solved").forEach { s ->
                    FilterChip(
                        selected = status == s,
                        onClick = { status = s },
                        label = { Text(s) },
                        shape = RoundedCornerShape(8.dp),
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = AccentBlue, selectedLabelColor = Color.White)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Resolution Text", fontWeight = FontWeight.Bold, color = PrimaryBlue)
            OutlinedTextField(
                value = resolution, onValueChange = { resolution = it },
                placeholder = { Text("How was this resolved?") },
                modifier = Modifier.fillMaxWidth().height(150.dp).padding(top = 8.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))
            Button(
                onClick = { onUpdate(issue.copy(status = status, resolution = resolution)) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Submit Changes", fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
fun ReportIssueScreen(onIssueSubmitted: (String, String) -> Unit, onNavigateBack: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTopBar("New Request", onNavigateBack)
        Column(modifier = Modifier.padding(24.dp)) {
            Text("What's happening?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
            Spacer(modifier = Modifier.height(24.dp))
            
            OutlinedTextField(
                value = title, onValueChange = { title = it }, label = { Text("Short Summary") },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = description, onValueChange = { description = it }, label = { Text("Detailed Description") },
                modifier = Modifier.fillMaxWidth().height(200.dp), shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { if (title.isNotBlank()) onIssueSubmitted(title, description) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Send Ticket", fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
fun ViewRequestsScreen(issues: List<Issue>, onNavigateBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTopBar("My Requests", onNavigateBack)
        if (issues.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No tickets yet.", color = PrimaryBlue.copy(alpha = 0.5f))
            }
        } else {
            LazyColumn(contentPadding = PaddingValues(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(issues) { issue ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                                Text(issue.title, fontWeight = FontWeight.Bold, color = PrimaryBlue, modifier = Modifier.weight(1f))
                                StatusLabel(issue.status)
                            }
                            Text(issue.description, fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(top = 8.dp))
                            if (issue.resolution.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(SoftBlueBg).padding(12.dp)) {
                                    Column {
                                        Text("Admin Response:", fontWeight = FontWeight.ExtraBold, color = AccentBlue, fontSize = 11.sp)
                                        Text(issue.resolution, fontSize = 14.sp, color = PrimaryBlue)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminManageTicketsScreen(issues: List<Issue>, onIssueClick: (String) -> Unit, onNavigateBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTopBar("Manage Tickets", onNavigateBack)
        LazyColumn(contentPadding = PaddingValues(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(issues) { issue ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onIssueClick(issue.id) },
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(issue.title, fontWeight = FontWeight.Bold, color = PrimaryBlue)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(issue.creatorUsername, fontSize = 12.sp, color = AccentBlue)
                                Text(" • ", color = Color.LightGray)
                                Text(issue.status, fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = AccentBlue)
                    }
                }
            }
        }
    }
}
