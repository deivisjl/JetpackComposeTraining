package com.deivisjl.jetpackapp.components.navigation.examples

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(navigateToDetail: () -> Unit) {

    var showView = rememberSaveable() { mutableStateOf(false) }

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.weight(1f))
        Text("LOGIN", fontSize = 30.sp)
        Spacer(Modifier.weight(1f))
        Button(onClick = { navigateToDetail() }) {
            Text("Navegar")
        }
        Spacer(Modifier.weight(1f))
    }

    if (showView.value) {

        BackHandler() {
            showView.value = false
        }

        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Red)
        )
    }
}