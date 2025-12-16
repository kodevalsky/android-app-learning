package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Preview
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

class LoggedInActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainContent()
            }
        }
    }
}
@Composable
private fun MainContent() {
    val navController = rememberNavController()
    var currentRoute by remember { mutableStateOf(OverviewScreen.route) }
    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = {
        NavigationBar {
            NavigationBarItem(
                selected = currentRoute == OverviewScreen.route,
                onClick = {
                    currentRoute = OverviewScreen.route
                    navController.navigate(OverviewScreen.route) },
                icon = { Icon(
                    imageVector = Icons.Default.Preview,
                    contentDescription = "Overview",
                ) },
                label = { Text("Overview") },
            )
            NavigationBarItem(
                selected = currentRoute == Account.route,
                onClick = {
                    currentRoute = Account.route
                    navController.navigate(Account.route) },
                icon = { Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Account",
                ) },
                label = { Text("Account") },
            )
            NavigationBarItem(
                selected = currentRoute == Sensor.route,
                onClick = {
                    currentRoute = Sensor.route
                    navController.navigate(Sensor.route) },
                icon = { Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = "Sensor",
                ) },
                label = { Text("Sensor") },
            )
            NavigationBarItem(
                selected = currentRoute == Intents.route,
                onClick = {
                    currentRoute = Intents.route
                    navController.navigate(Intents.route) },
                icon = { Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Intents",
                ) },
                label = { Text("Intents") },
            )

        }
    })
    { innerPadding ->
        NavigationManager(innerPadding, navController)

    }
}

@Composable
private fun NavigationManager(innerPadding: PaddingValues, navController : NavHostController){
    NavHost(
        navController = navController,
        startDestination = OverviewScreen.route,
        modifier = Modifier.padding(innerPadding)
    ){
        composable(OverviewScreen.route) {
            Text("Overview", modifier = Modifier.fillMaxSize())
        }
        composable(Account.route){
            Text("Account", modifier = Modifier.fillMaxSize())
        }
        composable(Sensor.route){
            Text("Sensor", modifier = Modifier.fillMaxSize())
        }
        composable(Intents.route){
            Text("Intents", modifier = Modifier.fillMaxSize())
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationPreview() {
    MyApplicationTheme {
        MainContent()
    }
}

