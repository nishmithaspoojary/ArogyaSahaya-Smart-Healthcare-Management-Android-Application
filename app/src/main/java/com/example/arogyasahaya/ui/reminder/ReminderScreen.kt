package com.example.arogyasahaya.ui.reminder

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.arogyasahaya.model.Reminder
import com.google.firebase.database.FirebaseDatabase

@Composable
fun ReminderScreen() {

    val context = LocalContext.current

    var medicineName by remember {
        mutableStateOf("")
    }

    var time by remember {
        mutableStateOf("")
    }

    val reminderList = remember {
        mutableStateListOf<Reminder>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Medicine Reminder",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = medicineName,
            onValueChange = {
                medicineName = it
            },
            label = {
                Text("Medicine Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = time,
            onValueChange = {
                time = it
            },
            label = {
                Text("Reminder Time")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {


                if (
                    medicineName.isNotEmpty() &&
                    time.isNotEmpty()
                ) {

                    val database =
                        FirebaseDatabase.getInstance()

                    val reference =
                        database.getReference("reminders")

                    val reminderId =
                        reference.push().key!!

                    val reminder = Reminder(
                        medicineName,
                        time
                    )

                    reference
                        .child(reminderId)
                        .setValue(reminder)

                    reminderList.add(reminder)

                    Toast.makeText(
                        context,
                        "Reminder Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    medicineName = ""
                    time = ""
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Add Reminder")
        }

        Spacer(modifier = Modifier.height(25.dp))

        LazyColumn {

            items(reminderList) { reminder ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text =
                                "Medicine: ${reminder.medicineName}"
                        )

                        Spacer(
                            modifier = Modifier.height(5.dp)
                        )

                        Text(
                            text =
                                "Time: ${reminder.time}"
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewReminderScreen() {
    ReminderScreen()
}