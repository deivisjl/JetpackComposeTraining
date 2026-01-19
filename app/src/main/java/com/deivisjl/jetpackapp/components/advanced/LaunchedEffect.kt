package com.deivisjl.jetpackapp.components.advanced

import android.content.IntentSender
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun MyLaunchedEffect(modifier: Modifier = Modifier, onFinished: ()-> Unit) {
    var timeLeft = rememberSaveable() { mutableIntStateOf(5) }

    LaunchedEffect(timeLeft) {
        if(timeLeft > 0){
            delay(1000)
            timeLeft --
        }else{
            onFinished()
        }
    }

    LaunchedEffect(Unit) {
        //Se ejecuta solo una vez
    }

    Box(modifier = Modifier.size(150.dp), Alignment.Center){
        Text(text = if(timeLeft > 0) timeLeft.value.toString() else "BOOOOM", fontSize = 30.sp)
    }
}