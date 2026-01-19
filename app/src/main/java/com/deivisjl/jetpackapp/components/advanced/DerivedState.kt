package com.deivisjl.jetpackapp.components.advanced

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyDerivedState(modifier: Modifier = Modifier) {
    var email = rememberSaveable() { mutableStateOf("") }
    var password = rememberSaveable() { mutableStateOf("") }

    val isFormValid = rememberSaveable(email.value, password.value) {
        derivedStateOf {
            email.value.contains("@") && password.value.length > 4
        }
    }


    Column(
        modifier = Modifier.background(Color.White)
    ) {
        TextField(value = email.value, onValueChange = { email.value = it })
        Spacer(Modifier.height(4.dp))
        TextField(value = password.value, onValueChange = { password.value = it })
        Spacer(Modifier.height(24.dp))
        Button(onClick = {}, enabled = isFormValid.value) {
            Text("Login")
        }
    }
}