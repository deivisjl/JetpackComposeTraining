package com.deivisjl.jetpackapp.components.navigation.examples

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(navigateBack: ()-> Unit, navigateToDetail: (String)->Unit ) {

    var texto = rememberSaveable() { mutableStateOf("") }

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.weight(1f))
        Text("HOME", fontSize = 30.sp)
        Spacer(Modifier.weight(1f))
        Row() {
            TextField(texto.value, onValueChange = { texto.value = it }, modifier = Modifier.weight(1f))
            Button(onClick = { navigateToDetail(texto.value) }) { Text("Detail") }
        }
        Spacer(Modifier.weight(1f))
        Button(onClick = { navigateBack() }) {
            Text("Atrás")
        }
        Spacer(Modifier.weight(1f))
    }
}