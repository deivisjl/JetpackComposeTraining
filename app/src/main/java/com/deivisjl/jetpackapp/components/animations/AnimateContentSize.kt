package com.deivisjl.jetpackapp.components.animations

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyAnimateContentSize(modifier: Modifier = Modifier) {
    var expanded = rememberSaveable() { mutableStateOf(false) }

    Box(Modifier
        .fillMaxWidth()
        .background(Color.Red)
        .animateContentSize()
        .height(if(expanded.value) 400.dp else 200.dp)
        .clickable(){ expanded.value = !expanded.value },
        contentAlignment = Alignment.Center
    ){
        Text("Hola")
    }

}