package com.example.dataapp.ui.screens.aunthentication.forgotpassword

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ForgotPasswordScreen(onReset: () -> Unit, onBack: () -> Unit) {

    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Forgot Password")

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter your email") }
        )

        Button(onClick = { onReset() }) {
            Text("Reset Password")
        }

        TextButton(onClick = { onBack() }) {
            Text("Back to Login")
        }
    }
}
