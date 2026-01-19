package com.deivisjl.jetpackapp.components

import androidx.compose.animation.core.rememberTransition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MySlider(modifier: Modifier = Modifier) {

    var myValue = rememberSaveable() { mutableStateOf(0f) }

    Column(modifier = modifier.padding(horizontal = 30.dp)){
        Slider(myValue.value, onValueChange = { myValue.value = it})
        Text(myValue.value.toString())
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MySliderAdvanced(modifier: Modifier = Modifier) {
    
    var example = rememberSaveable() { mutableStateOf(":(") }
    
    val state = rememberSaveable() { SliderState(
        value = 5f,
        valueRange = 0f..10f,
        steps = 3,
        onValueChangeFinished = { example.value = ":)"}
    ) }

    Column(modifier = modifier.padding(horizontal = 32.dp)) {
        Slider(state)
        Text(state.value.toString())
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyRangeSlider(modifier: Modifier = Modifier) {
    var state = rememberSaveable() { RangeSliderState(
        activeRangeStart = 3f,
        activeRangeEnd = 6f,
        valueRange = 0f..10f
    ) }
    Column(modifier = modifier.padding(horizontal = 30.dp)) {
        RangeSlider(state = state)
    }
}