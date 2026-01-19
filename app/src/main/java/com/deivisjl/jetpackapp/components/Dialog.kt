package com.deivisjl.jetpackapp.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.SecureFlagPolicy

@Composable
fun MyDialog(modifier: Modifier = Modifier) {

    var status = rememberSaveable() { mutableStateOf(true) }

    if(status.value){
        AlertDialog(
            onDismissRequest = { status.value = false },
            confirmButton = {
                Button(onClick = { status.value = false }, content = {})
                Text("¡Entendido!")
            },
            dismissButton = {
                TextButton(onClick = { status.value = false })  { }
                Text("Cancelar")
            },
            text = { Text("Esta es mi descripcion")},
            title = { Text("¿Quieres realizar esta acción?")},
            icon = { Icon(modifier = Modifier.size(52.dp), imageVector = Icons.Default.Info, contentDescription = null) },
            shape = RoundedCornerShape(12),
            containerColor = Color.White,
            iconContentColor = Color.Red,
            titleContentColor = Color.Red,
            textContentColor = Color.Red,
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true,
                securePolicy = SecureFlagPolicy.SecureOff
            )
        )
    }
}