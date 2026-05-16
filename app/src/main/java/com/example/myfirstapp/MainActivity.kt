package com.example.myfirstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavHostController
import androidx.compose.foundation.lazy.items

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

data class Student(
    var name:String,
    var course:String
)

@Composable
fun MyApp(){

    val navController= rememberNavController()

    val studentList=remember{mutableStateListOf<Student>()}
    NavHost(
        navController = navController,
        startDestination = "login"
    ){
        composable("login") {
            LoginScreen(navController)
        }

        composable("home") {
            Homescreen(navController)
        }

        composable("addStudent") {
            AddStudentScreen(navController, studentList)
        }

        composable("viewStudents") {
            ViewStudentScreen(navController, studentList)
        }
    }
}

@Composable
fun Homescreen(navController:NavHostController){
    Column(
        modifier=Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement=Arrangement.Center
    ){
        Text(text = "Student Management",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier=Modifier.height(20.dp))
        Button(
            onClick= {
                navController.navigate("addStudent")
            },
            modifier=Modifier.fillMaxWidth()
        ) {
            Text("Add Student")
        }
            Spacer(Modifier.height(10.dp))

            Button(
                onClick = {
                    navController.navigate("viewStudents")
                },
                modifier = Modifier.fillMaxWidth()
            ){
                Text("View Students")
            }

            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick ={
                    navController.navigate("login")
                },
                modifier = Modifier.fillMaxWidth()
            ){
                Text("Logout")
            }
        }
    }

@Composable

fun LoginScreen(navController:NavHostController) {

    val context = LocalContext.current

    var email by remember {mutableStateOf("")}
    var password by remember {mutableStateOf("")}

    Column(
        modifier= Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement=Arrangement.Center
    ){
        Text(
            text="Login",
            style=MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier=Modifier.height(20.dp))

        OutlinedTextField(
            value=email,
            onValueChange={email=it},
            label={Text("Email")},
            modifier=Modifier.fillMaxWidth()
        )

        Spacer(modifier=Modifier.height(12.dp))

        OutlinedTextField(
            value=password,
            onValueChange={password=it},
            label={Text("Password")},
            modifier=Modifier.fillMaxWidth()
        )
        Spacer(modifier=Modifier.height(20.dp))

        Button(
            onClick={
                if(email.trim().lowercase()=="admin@gmail.com"&& password=="1234"){
                    navController.navigate("home")
                }else{
                    Toast.makeText(context,"Invalid Credentials",Toast.LENGTH_SHORT).show()
                }
            },
            modifier=Modifier.fillMaxWidth()
        ){
            Text("Login")
        }
    }
}




@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstAppTheme {
        Greeting("Android")
    }
}

@Composable
fun Greeting(x0: String) {
    TODO("Not yet implemented")
}

@Composable
fun AddStudentScreen(
        navController: NavHostController,
        studentList:MutableList<Student>
    ){
        var name by remember {mutableStateOf("")}
        var course by remember {mutableStateOf("")}

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ){
            Text("Add Student",
                style= MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = name,
                onValueChange = {name = it},
                label = {Text("Student Name")},
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value= course,
                onValueChange = {course = it},
                label = {Text("Course")},
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    studentList.add(Student(name, course))
                    navController.navigate("viewStudents")
                },
                modifier = Modifier.fillMaxWidth()
            ){
                Text("Save Student")
            }
        }
    }

@Composable
fun ViewStudentScreen(
    navController: NavHostController,
    studentList:MutableList<Student>
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Student List", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn{

                    items(studentList.size) { index ->

                    val student = studentList[index]

                    Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(student.name)
                                Text(student.course)
                            }

                            Button(onClick = {
                                studentList.removeAt(index)
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }

            Button(
                onClick = {
                    navController.navigate("home")
                },
                modifier = Modifier.fillMaxWidth()
            )
            {
                Text("Back")
            }
        }
    }

