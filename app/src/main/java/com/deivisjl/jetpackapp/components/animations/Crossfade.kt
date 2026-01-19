package com.deivisjl.jetpackapp.components.animations

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.deivisjl.jetpackapp.components.navigation.examples.DetailScreen
import com.deivisjl.jetpackapp.components.navigation.examples.HomeScreen
import com.deivisjl.jetpackapp.components.navigation.examples.LoginScreen

@Composable
fun MyCrossfade(modifier: Modifier = Modifier) {
    var currentScreen = remember() { mutableStateOf("Home") }

    Column{
        Row(Modifier.padding(top = 32.dp)) {
            Text("Home", modifier = Modifier.clickable(){ currentScreen.value = "Home"})
            Text("Detail", modifier = Modifier.clickable(){ currentScreen.value = "Detail"})
            Text("Login", modifier = Modifier.clickable(){ currentScreen.value = "Login"})
        }

        Crossfade(targetState =  currentScreen.value) { screen ->
            when(screen){
                //"Home" -> HomeScreen(navigateBack = {}, navigateToDetail = { _, _ ->})
                "Detail" -> DetailScreen(id = "", navigateToSettings = {})
                "Login" -> LoginScreen {  }
            }
        }
    }
}