package com.deivisjl.jetpackapp.components.text

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyButtons(modifier: Modifier){
    Column(modifier = modifier){
        Button(onClick = {Log.i("TAG","Botón pulsado")},
            enabled = true,
            shape = RoundedCornerShape(20),
            border = BorderStroke(3.dp, Color.Red),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Red, containerColor = Color.White
            )) {
            Text("click me")
        }

        OutlinedButton(onClick = {}) {
            Text("Outlined")
        }

        TextButton(onClick = {}) {
            Text("TextButton")
        }

        ElevatedButton(onClick = {}) {
            Text("Elevated Button")
        }

        FilledTonalButton(onClick = {}){
            Text("FilledTonal Button")
        }
    }
}