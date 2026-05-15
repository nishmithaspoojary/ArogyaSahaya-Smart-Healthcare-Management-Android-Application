package com.example.arogyasahaya.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MainScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Arogya Sahaya",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                navController.navigate("profile")
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Profile")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                navController.navigate("reminder")
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Medicine Reminder")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                navController.navigate("vitals")
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Vital Tracking")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                navController.navigate("sos")
            },

            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Emergency SOS")
        }
        Button(
            onClick = {
                navController.navigate("bmi")
            }
        ) {
            Text("BMI Calculator")
        }
    }
}