package com.deivisjl.jetpackapp.components.advanced

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun InteractionSourceExample(modifier: Modifier = Modifier) {
    val interaction = rememberSaveable() { MutableInteractionSource() }
    val isPressed = interaction.collectIsPressedAsState()

    Box(
        Modifier
            .size(150.dp)
            .background(if (isPressed.value) Color.Red else Color.White)
            .clickable(interactionSource = interaction, indication = null) {},
        contentAlignment = Alignment.Center
    ){
        Text(text = if(isPressed.value) "Pulsado" else "Sin Pulsar")
    }
}