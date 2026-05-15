package com.example.arogyasahaya.ui.bmi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BmiScreen() {

    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    var bmiResult by remember { mutableStateOf("") }
    var bmiStatus by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "BMI Calculator",
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = weight,
                onValueChange = { weight = it },
                label = { Text("Weight (kg)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Height (meters)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {

                    val w = weight.toDoubleOrNull()
                    val h = height.toDoubleOrNull()

                    if (w != null && h != null && h > 0) {

                        val bmi = w / (h * h)

                        bmiResult = String.format("%.2f", bmi)

                        bmiStatus = when {
                            bmi < 18.5 -> "Underweight"
                            bmi < 25 -> "Normal"
                            bmi < 30 -> "Overweight"
                            else -> "Obese"
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate BMI")
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (bmiResult.isNotEmpty()) {

                Text(
                    text = "BMI: $bmiResult",
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Status: $bmiStatus",
                    fontSize = 20.sp
                )
            }
        }
    }
}