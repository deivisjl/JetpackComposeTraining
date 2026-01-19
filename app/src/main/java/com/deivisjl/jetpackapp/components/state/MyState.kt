package com.deivisjl.jetpackapp.components.state

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

@Composable
fun MyState(modifier: Modifier){
    var number = rememberSaveable(){ mutableStateOf(0) }

    Column(modifier = modifier) {
        StateExample1(number.value, onClick = { number.value += 1})
        StateExample2(number.value, onClick = { number.value += 1})
    }
}

@Composable
fun StateExample1(number: Int, onClick: () -> Unit){
    Text("Púlsame: ${number}", modifier = Modifier.clickable(){ onClick() })
}

@Composable
fun StateExample2(number: Int, onClick: () -> Unit){
    Text("Púlsame: ${number}", modifier = Modifier.clickable(){ onClick() })
}