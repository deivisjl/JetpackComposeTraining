package com.deivisjl.jetpackapp.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.deivisjl.jetpackapp.R
import kotlin.math.exp

@Composable
fun MyDropDownItem(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        DropdownMenuItem(
            modifier = Modifier.fillMaxWidth(),
            text = {
            Text("Ejemplo1")
        },
            leadingIcon = { Icon(painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "") },
            trailingIcon = { Icon(painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "") },
            enabled = true,
            onClick = {})
    }
}

@Composable
fun MyDropDownMenu(modifier: Modifier = Modifier) {
    var expanded = rememberSaveable() { mutableStateOf(false) }
    Box(modifier = modifier){
        Button(onClick = { expanded.value = true}) {
            Text("Ver Opciones")
        }

        DropdownMenu(expanded.value, onDismissRequest = { expanded.value = false}) {
            DropdownMenuItem(text = {Text("Opción 1")}, onClick = { expanded.value = false})
            DropdownMenuItem(text = {Text("Opción 2")}, onClick = { expanded.value = false})
            DropdownMenuItem(text = {Text("Opción 3")}, onClick = { expanded.value = false})
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyExposedDropDownMenu(modifier: Modifier = Modifier) {
    var expanded = rememberSaveable() { mutableStateOf(false)}
    var selection = rememberSaveable() { mutableStateOf("") }

    ExposedDropdownMenuBox(modifier = modifier, expanded = expanded.value, onExpandedChange = { expanded.value = !expanded.value }) {
        TextField(
            value = selection.value,
            onValueChange = {},
            readOnly = true,
            label = { Text("Idioma")},
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded.value)
            }
        )
        DropdownMenu(expanded.value, onDismissRequest = { expanded.value = false}) {
            DropdownMenuItem(text = {Text("Opción 1")}, onClick = { selection.value = "Opción 1" })
            DropdownMenuItem(text = {Text("Opción 2")}, onClick = { selection.value = "Opción 2" })
            DropdownMenuItem(text = {Text("Opción 3")}, onClick = { selection.value = "Opción 3" })
        }
    }
}