package com.deivisjl.jetpackapp.components.text

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun MyTextFieldParent(modifier: Modifier){
    var user = rememberSaveable() { mutableStateOf("") }
    var usuario = rememberSaveable() { mutableStateOf("") }

    Column(modifier = modifier){
        MyTextField(user.value, {user.value = it})
        MySecondTextField(usuario.value, {usuario.value = it})
        MyAdvancedTextField(usuario.value, {usuario.value = it})
        MyPasswordTextField(usuario.value, {usuario.value = it})
        MyOutlinedTextField(usuario.value, {usuario.value = it})
    }
}

@Composable
fun MyTextField(user:String, onUserChange:(String)-> Unit){
    TextField(user, onValueChange = { onUserChange(it) })
}

@Composable
fun MySecondTextField(value:String, onValueChange:(String)-> Unit){
    TextField(value, onValueChange = { onValueChange(it) }, label = {Text("Ingrese el usuario")})
}

@Composable
fun MyAdvancedTextField(value:String, onValueChange:(String)-> Unit) {
    TextField(value,onValueChange = {
        if(it.contains("a"))
        {
            onValueChange(it.replace("a",""))
        }
        else
        {
            onValueChange(it)
        }
    })
}

@Composable
fun MyPasswordTextField(value:String, onValueChange:(String)-> Unit) {

    var passwordHidden = rememberSaveable() { mutableStateOf(false)}

    TextField(value = value, onValueChange = {onValueChange(it)}, singleLine = true, label = {Text("Introduce tu contraseña")},
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = if(passwordHidden.value) PasswordVisualTransformation() else VisualTransformation.None,
        trailingIcon = {
            //Text(text = if(passwordHidden.value) "Mostrar" else "Ocultar", modifier = Modifier.clickable(){passwordHidden = !passwordHidden})
            Text(text = if(passwordHidden.value) "Mostrar" else "Ocultar")
        })
}

@Composable
fun MyOutlinedTextField(value:String, onValueChange:(String)-> Unit){
    OutlinedTextField(value = value, onValueChange ={onValueChange(it)})
    //BasicTextField(value = value, onValueChange ={onValueChange(it)})
}