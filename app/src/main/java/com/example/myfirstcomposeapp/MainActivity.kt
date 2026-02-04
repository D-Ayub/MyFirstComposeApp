package com.example.myfirstcomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.SemanticsProperties.ContentDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.myfirstcomposeapp.ui.theme.MyFirstComposeAppTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstComposeAppTheme {
                AppNavigation()
            }
        }
    }
}

data class User(val name: String, val role: String, val isAdmin: Boolean)
val team = listOf(
    User("Ivan", "Менеджер", true),
    User("Влад", "Уборщик", false),
    User("Алекс", "Мидл-разработчик", true),
    User("Мария", "Дизайнер", true),
    User("Олег", "Логистик", false),
    User("Настя", "Инструктор", true)
)

@Composable
fun TeamScreen(onUserClick: (String) -> Unit) {
    var selectedName by remember { mutableStateOf("Никто не выбран") }
    var SearchQuery by remember { mutableStateOf("") }

    val filteredList = team.filter { user ->
        user.name.contains(SearchQuery, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Выбран: $selectedName",
            modifier = Modifier.padding(16.dp),
            fontSize = 24.sp,
            color = Color.Blue
        )

        TextField(
            value = SearchQuery,
            onValueChange = {newText ->
                SearchQuery = newText
            },
            label = {Text("Поиск сотрудника")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(filteredList) { item ->
                UserCard(
                    user = item,
                    onUserClick = { name -> onUserClick(name) }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun UserCard(user: User, onUserClick: (String)-> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onUserClick(user.name) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = user.name, fontSize = 20.sp)
            Text(text = user.role, color = Color.Gray)
            if (user.isAdmin){
                Text(text = "Admin", color = Color.Red, fontSize = 12.sp)
            }
        }
        Button(onClick = {println("Удаляем ${user.name}")}){
            Text("X")
        }
    }
}

@Composable
fun FirstScreen(onNavigate: () -> Unit){
    Column(modifier = Modifier.fillMaxSize(), Arrangement.Bottom, Alignment.CenterHorizontally) {
        Text(text = "Это первый экран", fontSize = 24.sp)
        Button(onClick = onNavigate) {
            Text("Вперед ко второму экрану!")
        }
    }
}

@Composable
fun SecondScreen(userName: String, onBack: () -> Unit){
    Column(modifier = Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally){
        Text("Привет $userName!", fontSize = 30.sp)
        Button(onClick = onBack) {
            Text("Назад")
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "team_list") {
        composable("team_list") {
            TeamScreen(onUserClick = {name ->
                navController.navigate("profile/$name")
            })
        }

        composable("profile/{userName}") {backStackEntry ->
            val name = backStackEntry.arguments?.getString("userName") ?: "Неизвестный"
            SecondScreen(userName = name) {
                navController.popBackStack()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstComposeAppTheme {
        AppNavigation()
    }
}