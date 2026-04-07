package com.example.mealswap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Orange = Color(0xFFE4803B)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MealSwapApp()
        }
    }
}

@Composable
fun MealSwapApp() {

    var screen by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = screen == "home",
                    onClick = { screen = "home" },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = screen == "add",
                    onClick = { screen = "add" },
                    icon = { Icon(Icons.Default.Add, null) },
                    label = { Text("Add") }
                )

                NavigationBarItem(
                    selected = screen == "messages",
                    onClick = { screen = "messages" },
                    icon = { Icon(Icons.Default.Email, null) },
                    label = { Text("Messages") }
                )

                NavigationBarItem(
                    selected = screen == "profile",
                    onClick = { screen = "profile" },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->

        Box(modifier = Modifier.padding(padding)) {

            when (screen) {
                "home" -> HomeScreen()
                "add" -> AddFoodScreen()
                "messages" -> MessagesScreen()
                "profile" -> ProfileScreen()
            }
        }
    }
}

data class Meal(
    val title: String,
    val location: String
)

val meals = listOf(
    Meal("Lasagne", "Pickup today 20:00"),
    Meal("Cheese Burger", "Pickup today 19:00")
)

@Composable
fun HomeScreen() {

    var search by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            "Meal Swap",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            placeholder = { Text("Search meals...") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Search, null)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(meals) { meal ->
                FoodCard(meal)
            }
        }
    }
}

@Composable
fun FoodCard(meal: Meal) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(Color.LightGray)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                meal.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(meal.location, color = Color.Gray)

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Orange
                )
            ) {
                Text("Request trade")
            }
        }
    }
}

@Composable
fun AddFoodScreen() {

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Add Food", fontSize = 26.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Orange
            )
        ) {
            Text("Post")
        }
    }
}

data class Message(
    val name: String,
    val text: String
)

val messages = listOf(
    Message("Jonas", "Do you have the lasagne?"),
    Message("Simon", "Is the burger still available?")
)

@Composable
fun MessagesScreen() {

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            "Messages",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(messages) { msg ->
                MessageItem(msg)
            }
        }
    }
}

@Composable
fun MessageItem(msg: Message) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Orange, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                msg.name.first().toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {

            Text(msg.name, fontWeight = FontWeight.Bold)

            Text(msg.text, color = Color.Gray)
        }
    }
}

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Profile", fontSize = 26.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Orange, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, null, tint = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text("Tim", fontSize = 22.sp, fontWeight = FontWeight.Bold)

        Text("Member since February 2026", color = Color.Gray)

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Text("Active trades: 2")

                Text("Completed trades: 14")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Orange
            )
        ) {
            Text("Log out")
        }
    }
}