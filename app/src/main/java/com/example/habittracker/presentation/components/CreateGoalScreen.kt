package com.example.habittracker.presentation.components

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.work.Data
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.habittracker.data.worker.SendRemindersWorker
import com.example.habittracker.presentation.viewmodel.HabitViewModel
import com.example.habittracker.ui.theme.HabitTrackerTheme
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CreateGoalScreen(viewModel: HabitViewModel = hiltViewModel(), onBackClicked: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var targetValue by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var sendReminders by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Goal Screen") },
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
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Send Reminders")
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = sendReminders,
                    onCheckedChange = { sendReminders = it }
                )
            }

            Button(
                onClick = {
                    viewModel.addHabit(
                        name = title,
                        desc = desc,
                        duration = duration,
                        targetValue = targetValue,
                        sendReminders = sendReminders
                    ) { isHabitInserted ->
                        Log.d("TAG", "CreateGoalScreen: Habit inserted with ID: $isHabitInserted")
                        if (isHabitInserted != -1L && sendReminders) {
                            startTheReminders(context, isHabitInserted)
                        }
                        onBackClicked()
                    }
                }
            ) {
                Text("Create a Goal")
            }
        }
    }
}

fun startTheReminders(context: Context, isHabitInserted: Long) {

    Log.d("TAG", "startTheReminders: Scheduling reminders")

    val inputData = Data.Builder()
        .putString("title", "Habit Reminder")
        .putString("message", "Don't forget to complete your habit today!")
        .putInt("habit_id", isHabitInserted.toInt())
        .build()

    val sendPeriodicReminders = PeriodicWorkRequestBuilder<SendRemindersWorker>(
        2,
        TimeUnit.HOURS
    ).addTag("send_reminders")
        .setInputData(inputData)
        .setInitialDelay(2, TimeUnit.HOURS)
        .build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        "send_reminders",
        androidx.work.ExistingPeriodicWorkPolicy.REPLACE,
        sendPeriodicReminders
    )

    WorkManager.getInstance(context).getWorkInfosForUniqueWorkLiveData(
        "send_reminders")
        .observeForever { workInfos ->
        workInfos.forEach { workInfo ->
            Log.d("TAG", "startTheReminders: Work status: ${workInfo.outputData}")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CreateGoalScreenPreview(modifier: Modifier = Modifier) {

    HabitTrackerTheme {
        CreateGoalScreen { }
    }

}