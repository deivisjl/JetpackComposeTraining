package com.deivisjl.jetpackapp.components.animations

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp

@Composable
fun FullAnimatedAsState(modifier: Modifier = Modifier) {
    var isSelected = rememberSaveable() { mutableStateOf(false) }

    val animatedColor = animateColorAsState(
        targetValue = if (isSelected.value) Color.Red else Color.Blue
    )

    val animateSize = animateDpAsState(
        targetValue = if (isSelected.value) 300.dp else 150.dp
    )

    val animateOffSet = animateOffsetAsState(
        targetValue = if (isSelected.value) Offset(0f, 100f) else Offset(0f, 0f)
    )

    val animatedFloat = animateFloatAsState(
        targetValue = if (isSelected.value) 1f else 0f
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(32.dp))
        Button(onClick = { isSelected.value = !isSelected.value }) {
            Text("Seleccionar")
        }

        Text("Float: %.2f".format(animatedFloat.value))

        Spacer(Modifier.height(32.dp))

        Box(Modifier
            .offset(animateOffSet.value.x.dp, animateOffSet.value.y.dp)
            .size(animateSize.value)
            .background(animatedColor.value))
    }
}