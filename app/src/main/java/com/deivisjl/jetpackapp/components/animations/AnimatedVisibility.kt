package com.deivisjl.jetpackapp.components.animations

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyAnimatedVisibility(modifier: Modifier = Modifier) {
    var showView = rememberSaveable() { mutableStateOf(true) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(50.dp))
        Button(onClick = { showView.value = !showView.value}) {
            Text("Mostrar/Ocultar")
        }
        Spacer(Modifier.height(50.dp))

        //if(showView.value){
        AnimatedVisibility(showView.value, enter = scaleIn(), exit = scaleOut()) {
            Box(modifier = Modifier
                .fillMaxSize()
                .height(150.dp)
                .background(Color.Red))
        }
    }
}
