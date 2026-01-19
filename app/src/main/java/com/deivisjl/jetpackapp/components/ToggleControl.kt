package com.deivisjl.jetpackapp.components

import android.widget.RadioButton
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import com.deivisjl.jetpackapp.R
import com.deivisjl.jetpackapp.components.state.CheckboxState
import com.deivisjl.jetpackapp.components.state.MyState

@Composable
fun MySwitch(modifier: Modifier = Modifier) {

    var switchState = rememberSaveable() { mutableStateOf(true) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Switch(switchState.value,
            onCheckedChange = {switchState.value = it},
            thumbContent = { Icon(painterResource(R.drawable.ic_launcher_background), contentDescription = "") },
            enabled = true,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.Red, uncheckedThumbColor = Color.Blue))
    }
}

@Composable
fun MyCheckbox(modifier: Modifier = Modifier) {

    var state = rememberSaveable() { mutableStateOf(true) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable{state.value = !state.value}){
            Checkbox(checked = state.value, onCheckedChange = {state.value = it},
                enabled = true)
            Spacer(Modifier.width(12.dp))
            Text("Acepto los términos y condiciones")
        }
    }
}

@Composable
fun ChekBoxWithText(modifier: Modifier = Modifier, checkboxState: CheckboxState, onCheckChange:(CheckboxState)-> Unit) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable{onCheckChange(checkboxState)}){
            Checkbox(checked = checkboxState.checked, onCheckedChange = {onCheckChange(checkboxState)},
                enabled = true)
            Spacer(Modifier.width(12.dp))
            Text(checkboxState.label)
        }
    }
}

@Composable
fun ParentCheckBoxes(modifier: Modifier = Modifier) {

    var state = rememberSaveable() {
        mutableStateOf(listOf(
            CheckboxState("terms","Aceptar los términos y condiciones", false),
            CheckboxState("newsletter","Recibir la newletter", true)
        ))
    }

    Column(modifier = modifier.fillMaxSize()) {
        state.value.forEach { myState ->
            ChekBoxWithText(checkboxState = myState){
                state.value = state.value.map {
                    if(it.id == myState.id)
                    {
                        myState.copy(checked = !myState.checked)
                    }
                    else
                    {
                        it
                    }
                }
            }
        }
    }
}

@Composable
fun TriStateCheckBox(modifier: Modifier = Modifier) {
    var child1 = rememberSaveable() { mutableStateOf(false)}
    var child2 = rememberSaveable() { mutableStateOf(false)}
    var parentState = rememberSaveable() { mutableStateOf(ToggleableState.Off)}

    LaunchedEffect(child1,child2) {
        parentState.value = when {
            child1.value && child2.value -> ToggleableState.On
            !child1.value && !child2.value -> ToggleableState.Off
            else -> ToggleableState.Indeterminate
        }
    }

    Column(modifier = modifier) {

        /*Row(verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckBox(parentState.value, onClick = {
                val newState = parentState.value =! ToggleableState.On
                child1 = newState
                child2 = child1
            })
            Text("Seleccionar todo")
        }*/

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child1.value, onCheckedChange = { child1.value = it})
            Text("Ejemplo1")
        }

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp)) {
            Checkbox(child2.value, onCheckedChange = { child2.value = it})
            Text("Ejemplo2")
        }
    }
}

@Composable
fun MyRadioButton(modifier: Modifier = Modifier) {
    var state = rememberSaveable() { mutableStateOf(false)}

    Row(modifier= modifier, verticalAlignment = Alignment.CenterVertically){
        RadioButton(
            selected = state.value,
            onClick = {state.value = true},
            enabled = true,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.Red,
                unselectedColor = Color.Yellow,
                disabledSelectedColor = Color.Green
            )
        )
        Text("Ejemplo 1")
    }
}

@Composable
fun MyRadioButtonList(modifier: Modifier = Modifier) {
    var selectedName = rememberSaveable() { mutableStateOf("")}

    Column() {
        RadioButtonComponent(name="myName",selectedName = selectedName.value){ selectedName.value = it}
        RadioButtonComponent(name="myNameTwo",selectedName = selectedName.value){ selectedName.value = it}
        RadioButtonComponent(name="myNameThree",selectedName = selectedName.value){ selectedName.value = it}
    }
}

@Composable
fun RadioButtonComponent(name:String, selectedName:String, onItemSelected:(String) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = name == selectedName, onClick = {onItemSelected(name)})
        Text(name, modifier = Modifier.clickable(){onItemSelected(name)})
    }
}