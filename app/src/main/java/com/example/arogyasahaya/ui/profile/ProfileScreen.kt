package com.example.arogyasahaya.ui.profile

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.arogyasahaya.model.Profile
import com.google.firebase.database.FirebaseDatabase

@Composable
fun ProfileScreen() {

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var disease by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Patient Profile",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = bloodGroup,
            onValueChange = { bloodGroup = it },
            label = { Text("Blood Group") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = disease,
            onValueChange = { disease = it },
            label = { Text("Disease History") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                if (
                    name.isNotEmpty() &&
                    age.isNotEmpty() &&
                    bloodGroup.isNotEmpty() &&
                    disease.isNotEmpty()
                ) {

                    val database =
                        FirebaseDatabase.getInstance()

                    val reference =
                        database.getReference("profiles")

                    val profileId =
                        reference.push().key!!

                    val profile = Profile(
                        name,
                        age,
                        bloodGroup,
                        disease
                    )

                    reference
                        .child(profileId)
                        .setValue(profile)

                    Toast.makeText(
                        context,
                        "Profile Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    name = ""
                    age = ""
                    bloodGroup = ""
                    disease = ""
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Save Profile")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewProfileScreen() {
    ProfileScreen()
}