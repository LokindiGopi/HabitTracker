package com.example.habittracker.presentation.components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.habittracker.presentation.viewmodel.HabitViewModel
import com.example.habittracker.ui.theme.HabitTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CreateGoalScreen(viewModel: HabitViewModel = hiltViewModel(),onBackClicked:()-> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var targetValue by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Create Goal Screen")},
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onBackClicked()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )

        },
    ) {
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Habit Name") })

            Spacer(modifier = Modifier.padding(4.dp))

            OutlinedTextField(
                value = desc,
                onValueChange = { desc = it },
                label = { Text("Description") })

            Spacer(modifier = Modifier.padding(4.dp))

            OutlinedTextField(
                value = targetValue,
                onValueChange = { targetValue = it },
                label = { Text("Target value") })

            Spacer(modifier = Modifier.padding(4.dp))
            OutlinedTextField(
                value = duration,
                onValueChange = { duration = it },
                label = { Text("Duration") })

            Button(
                onClick = {
                    viewModel.addHabit(title, desc, duration, targetValue)
                    onBackClicked()
                }
            ) {
                Text("Create a Goal")
            }
        }
    }


}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CreateGoalScreenPreview(modifier: Modifier = Modifier) {

    HabitTrackerTheme {
        CreateGoalScreen {  }
    }

}