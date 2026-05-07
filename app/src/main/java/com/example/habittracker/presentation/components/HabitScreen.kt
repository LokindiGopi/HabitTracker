package com.example.habittracker.presentation.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.presentation.viewmodel.HabitViewModel
import com.example.habittracker.presentation.viewmodel.UIState
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.Unit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitScreen(
    viewModel: HabitViewModel = hiltViewModel(),
    onHabitDetailClicked: (habitId: Int) -> Unit,
    onCreateGoalScreen: () -> Unit
) {

    val state by viewModel.habitResult.collectAsState()

    //val showDialog = remember { mutableStateOf(false) }

    val launcher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                // Permission granted, you can proceed with sending notifications
            } else {
                // Permission denied, handle accordingly (e.g., show a message to the user)
            }
        }

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) != android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {
            launcher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Habit Tracker") }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue, titleContentColor = Color.White
                )
            )
        }, floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onCreateGoalScreen()
                    //showDialog.value = true
                }) {
                Text(text = "+Create Goal", modifier = Modifier.padding(horizontal = 8.dp))
            }
        }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (state) {
                UIState.Loading -> {
                    Text("Loading..!")
                }

                is UIState.Success -> {

                    val habits = (state as UIState.Success).habit

                    LazyColumn {
                        items(habits.size) { habit ->

                            HabitItem(habit = habits[habit], onCardClicked = {
                                onHabitDetailClicked(habits[habit].id)
                            }, onDailyProgressDone = {
                                viewModel.toggleHabit(habits[habit])
                            })
                        }
                    }
                }
            }

        }

    }

//    if (showDialog.value) {
//        var title by remember { mutableStateOf("") }
//        var desc by remember { mutableStateOf("") }
//        var targetValue by remember { mutableStateOf("") }
//        var duration by remember { mutableStateOf("") }
//        AlertDialog(onDismissRequest = { showDialog.value = false }, title = {
//            Text("Add Habit")
//        }, text = {
//            Column {
//                OutlinedTextField(
//                    value = title,
//                    onValueChange = { title = it },
//                    label = { Text("Habit Name") })
//                Spacer(modifier = Modifier.padding(4.dp))
//                OutlinedTextField(
//                    value = desc,
//                    onValueChange = { desc = it },
//                    label = { Text("Description") })
//                Spacer(modifier = Modifier.padding(4.dp))
//                OutlinedTextField(
//                    value = targetValue,
//                    onValueChange = { targetValue = it },
//                    label = { Text("Target value") })
//                Spacer(modifier = Modifier.padding(4.dp))
//                OutlinedTextField(
//                    value = duration,
//                    onValueChange = { duration = it },
//                    label = { Text("Duration") })
//            }
//        }, confirmButton = {
//            Button(
//                onClick = {
//                    if (title.isNotBlank()) {
//                        viewModel.addHabit(title, desc, duration, targetValue)
//                        showDialog.value = false
//                    }
//                }) {
//                Text("Save")
//            }
//
//
//        }, dismissButton = {
//            TextButton(
//                onClick = { showDialog.value = false }) {
//                Text("Cancel")
//            }
//        })
//    }

}

@Composable
fun HabitItem(habit: Habit, onDailyProgressDone: () -> Unit, onCardClicked: () -> Unit) {
    val currentValue = remember { mutableIntStateOf(0) }
    val progress = currentValue.intValue / habit.targetValue.toFloat()

    val calender = Calendar.getInstance()
    calender.add(Calendar.DAY_OF_YEAR, habit.duration.toInt() - habit.completedDates.size)

    val sdf = SimpleDateFormat("MMM dd yyyy", Locale.getDefault())

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clickable { onCardClicked() },
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(
            2.dp, color = Color.Green
        )
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            val (name, streak, cardStats, linearProgress, quickField, outlinedButton, quickAddButton, rowDate, dateText) = createRefs()
            Text(
                text = habit.name, modifier = Modifier.constrainAs(name) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }, fontWeight = FontWeight.Bold, fontSize = 20.sp
            )

            Text(
                text = "Streak: ${habit.completedDates.size} days",
                modifier = Modifier
                    .background(Color.Green, shape = RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
                    .constrainAs(streak) {
                        bottom.linkTo(name.bottom)
                        end.linkTo(parent.end)
                    })
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
                    .constrainAs(cardStats) {
                        top.linkTo(name.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }, colors = CardDefaults.cardColors(
                    containerColor = Color(229, 251, 229)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Text("Current")
                    Text("Target")
                    Text("Progress")
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Text("${currentValue.intValue}Km")
                    Text("${habit.targetValue}Km")
                    Text("${(progress * 100).toInt()}%")
                }

            }
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(25.dp)
                    .padding(top = 10.dp)
                    .constrainAs(linearProgress) {
                        top.linkTo(cardStats.bottom)
                        start.linkTo(parent.start)
                    },
                color = Color.Green,
                trackColor = Color.White
            )

            Text(
                text = "Quick Actions",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .constrainAs(quickField) {
                        top.linkTo(linearProgress.bottom)
                        start.linkTo(parent.start)
                    })
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .constrainAs(outlinedButton) {
                        top.linkTo(quickField.bottom)
                        start.linkTo(parent.start)
                    },
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (currentValue.intValue < habit.targetValue.toInt()) {
                            currentValue.intValue = currentValue.intValue + 1
                        } else if (currentValue.intValue == habit.targetValue.toInt()) {
                            onDailyProgressDone()
                        }
                    }, modifier = Modifier.weight(1f)
                ) {
                    Text("+ 1 Km")
                }
                OutlinedButton(
                    onClick = {
                        currentValue.intValue = habit.targetValue.toInt()
                        onDailyProgressDone()
                    }, modifier = Modifier.weight(1f)
                ) {
                    Text("Done")
                }
            }

            TextButton(onClick = {}, modifier = Modifier.constrainAs(quickAddButton) {
                top.linkTo(outlinedButton.bottom)
                start.linkTo(outlinedButton.start)
            }) {
                Text(text = "Set Quick add", textAlign = TextAlign.Start)
            }

            Row(
                modifier = Modifier
                    .background(
                        Color(229, 251, 229), shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 6.dp, vertical = 3.dp)
                    .constrainAs(rowDate) {
                        top.linkTo(quickAddButton.bottom)
                        start.linkTo(quickAddButton.start)
                    }, verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AccountBox, contentDescription = "sample"
                )
                Text(text = "${habit.duration.toInt() - habit.completedDates.size} days left")

            }
            Text(
                text = "Due : ${sdf.format(calender.time)}",
                modifier = Modifier.constrainAs(dateText) {
                    top.linkTo(quickAddButton.bottom)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                })


        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HabitItemPreview() {
    HabitItem(
        habit = Habit(
            1,
            "Daily Walk",
            "",
            "",
            "",
            emptyList(),
            false
        ),
        onCardClicked = {},
        onDailyProgressDone = {}
    )
}