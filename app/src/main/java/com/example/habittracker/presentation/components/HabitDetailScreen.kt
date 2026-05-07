package com.example.habittracker.presentation.components

import android.annotation.SuppressLint
import android.widget.ProgressBar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.habittracker.ui.theme.HabitTrackerTheme


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HabitDetailScreen(modifier: Modifier = Modifier, habitId: String?, onBackClicked: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("HabitDetail Screen") },
                navigationIcon = {
                    IconButton(onClick = {
                        onBackClicked()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {

                    }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit"
                        )

                    }
                    IconButton(onClick = {

                    }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
            )

        },
        modifier = Modifier.fillMaxSize()

    ) {
        innerPaddingValues->
        ConstraintLayout(modifier = Modifier.padding(innerPaddingValues)) {
            val (headingText,progressBar,streakCard,lastActivityCard) = createRefs()
            val progress = 4 / 7f

            Text(
                text = "WorkOut",
                style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                modifier = Modifier.fillMaxWidth().constrainAs(headingText){
                    top.linkTo(parent.top, margin = 10.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
                textAlign = TextAlign.Center
            )
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(30.dp)
                    .padding(5.dp)
                    .constrainAs(progressBar) {
                        top.linkTo(headingText.bottom, margin = 10.dp)
                    },
                color = Color.Green,
                trackColor = Color.LightGray,
            )
            Card (
                modifier = Modifier.fillMaxWidth().padding(10.dp).constrainAs(streakCard){
                    top.linkTo(progressBar.bottom, margin = 10.dp)
                }
            ){
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🔥 Current Streak: 3 days")
                    Text("🏆 Best Streak: 7 days")
                }

            }

            Card(
                modifier = Modifier.fillMaxWidth().padding(10.dp).constrainAs(lastActivityCard){
                    top.linkTo(streakCard.bottom, margin = 10.dp)
                }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Last Completed")
                    Text("26 April 2026")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HabitDetailScreenPreview() {
    HabitTrackerTheme {
        HabitDetailScreen(habitId = "1") {

        }
    }
}
