package com.deivisjl.jetpackapp.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp

@Composable
fun Progress(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator(Modifier.size(50.dp),
            color = Color.Red,
            strokeWidth = 10.dp,
            trackColor = Color.Blue,
            strokeCap = StrokeCap.Round)

        Spacer(Modifier.height(24.dp))

        LinearProgressIndicator(color = Color.Red,
            trackColor = Color.Blue,
            strokeCap = StrokeCap.Round)
    }
}

@Composable
fun ProgressAdvanced(modifier: Modifier = Modifier) {
    var progress = rememberSaveable{ mutableFloatStateOf(0.5f) }
    val animatedProgress = animateFloatAsState(targetValue = progress.value)
    var isLoading = rememberSaveable{ mutableStateOf(false)  }

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        if(isLoading.value){
            CircularProgressIndicator(
                progress = { 0.5f },
                Modifier.size(50.dp),
                color = Color.Red,
                strokeWidth = 10.dp,
                trackColor = Color.Blue,
                strokeCap = StrokeCap.Round)
        }

        Spacer(Modifier.height(24.dp))

        LinearProgressIndicator(color = Color.Red,
            trackColor = Color.Blue,
            strokeCap = StrokeCap.Round)

        Row(Modifier.padding(24.dp)) {
            Button(onClick = {progress.value -= 0.1f}){Text("<-")}
            Spacer(Modifier.height(24.dp))
            Button(onClick = {progress.value += 0.1f}){Text("->")}
        }

        Button(onClick = {isLoading.value = !isLoading.value}) {
            Text("Show / Hide")
        }
    }
}