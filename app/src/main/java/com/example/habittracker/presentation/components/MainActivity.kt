package com.example.habittracker.presentation.components

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.presentation.viewmodel.HabitViewModel
import com.example.habittracker.presentation.viewmodel.UIState
import com.example.habittracker.ui.theme.HabitTrackerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabitTrackerTheme {
                AppNavigation()
            }
        }
    }
}













//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun HabitScreen(viewModel: HabitViewModel) {
//
//    val state by viewModel.habitResult.collectAsState()
//
//    val showDialog = remember { mutableStateOf(false) }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Habit Tracker") },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = Color.Blue,
//                    titleContentColor = Color.White
//                )
//            )
//        },
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = {
//                    showDialog.value = true
//                }
//            ) {
//                Text("+")
//            }
//        },
//        modifier = Modifier.fillMaxSize()
//    ) { innerPadding ->
//        Column(modifier = Modifier.padding(innerPadding)) {
//            when (state) {
//                UIState.Loading -> {
//                    Text("Loading..!")
//                }
//
//                is UIState.Success -> {
//
//                    val habits = (state as UIState.Success).habit
//
//                    LazyColumn {
//                        items(habits.size) { habit ->
//
//                            HabitItem(
//                                habit = habits[habit],
//                                onClick = {
//                                    viewModel.toggleHabit(habits[habit])
//                                }
//                            )
//                        }
//                    }
//                }
//            }
//
//        }
//
//    }
//
//    if (showDialog.value) {
//        var name by remember { mutableStateOf("") }
//        var desc by remember { mutableStateOf("") }
//        AlertDialog(
//            onDismissRequest = { showDialog.value = false },
//            title = {
//                Text("Add Habit")
//            },
//            text = {
//                Column {
//                    OutlinedTextField(
//                        value = name,
//                        onValueChange = { name = it },
//                        label = { Text("Habit Name") }
//                    )
//
//                    Spacer(modifier = Modifier.height(8.dp))
//
//                    OutlinedTextField(
//                        value = desc,
//                        onValueChange = { desc = it },
//                        label = { Text("Description") }
//                    )
//                }
//            },
//            confirmButton = {
//                Button(
//                    onClick = {
//                        if (name.isNotBlank()) {
//                            viewModel.addHabit(name, desc)
//                            showDialog.value = false
//                        }
//                    }
//                ) {
//                    Text("Save")
//                }
//
//
//            },
//            dismissButton = {
//                TextButton(
//                    onClick = { showDialog.value = false }
//                ) {
//                    Text("Cancel")
//                }
//            }
//            )
//    }
//
//}
//
//@Composable
//fun HabitItem(habit: Habit, onClick: () -> Unit) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(8.dp)
//            .clickable { onClick() }
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text(habit.name)
//            Text(habit.description)
//            Text("Streak: ${habit.completedDates.size} days")
//        }
//    }
//}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    HabitTrackerTheme {
//        Greeting("Android")
//    }
//}