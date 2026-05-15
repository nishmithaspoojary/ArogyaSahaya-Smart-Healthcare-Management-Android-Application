package com.example.arogyasahaya.ui.vitals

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
import com.example.arogyasahaya.model.Vital
import com.google.firebase.database.FirebaseDatabase

@Composable
fun VitalScreen() {

    val context = LocalContext.current

    var heartRate by remember {
        mutableStateOf("")
    }

    var bloodPressure by remember {
        mutableStateOf("")
    }

    var sugarLevel by remember {
        mutableStateOf("")
    }

    val vitalList = remember {
        mutableStateListOf<Vital>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Vital Tracking",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = heartRate,
            onValueChange = {
                heartRate = it
            },
            label = {
                Text("Heart Rate")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = bloodPressure,
            onValueChange = {
                bloodPressure = it
            },
            label = {
                Text("Blood Pressure")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = sugarLevel,
            onValueChange = {
                sugarLevel = it
            },
            label = {
                Text("Sugar Level")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (
                    heartRate.isNotEmpty() &&
                    bloodPressure.isNotEmpty() &&
                    sugarLevel.isNotEmpty()
                ) {

                    val database =
                        FirebaseDatabase.getInstance()

                    val reference =
                        database.getReference("vitals")

                    val vitalId =
                        reference.push().key!!

                    val vital = Vital(
                        heartRate,
                        bloodPressure,
                        sugarLevel
                    )

                    reference
                        .child(vitalId)
                        .setValue(vital)

                    vitalList.add(vital)

                    Toast.makeText(
                        context,
                        "Vitals Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    heartRate = ""
                    bloodPressure = ""
                    sugarLevel = ""
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Save Vitals")
        }

        Spacer(modifier = Modifier.height(25.dp))

        LazyColumn {

            items(vitalList) { vital ->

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
                                "Heart Rate: ${vital.heartRate}"
                        )

                        Spacer(
                            modifier = Modifier.height(5.dp)
                        )

                        Text(
                            text =
                                "Blood Pressure: ${vital.bloodPressure}"
                        )

                        Spacer(
                            modifier = Modifier.height(5.dp)
                        )

                        Text(
                            text =
                                "Sugar Level: ${vital.sugarLevel}"
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewVitalScreen() {
    VitalScreen()
}