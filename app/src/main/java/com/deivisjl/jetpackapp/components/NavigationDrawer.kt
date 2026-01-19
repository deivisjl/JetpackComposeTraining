package com.deivisjl.jetpackapp.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.deivisjl.jetpackapp.R
import com.deivisjl.jetpackapp.components.model.NavItem

@Composable
fun MyNavigationBar(modifier: Modifier = Modifier) {

    val itemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("Profile", Icons.Default.Person)
    )

    var selectedIndex = rememberSaveable( ) { mutableIntStateOf(0) }

    NavigationBar(
        containerColor = Color.Red,
        tonalElevation = 10.dp
    ) {
        itemList.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = index == selectedIndex.value,
                onClick = { selectedIndex.value = index },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = ""
                    )
                },
                label = { Text(item.name)},
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Red,
                    selectedTextColor = Color.White,
                    indicatorColor = Color.White,
                    unselectedIconColor = Color.White,
                    unselectedTextColor = Color.White,
                    disabledTextColor = Color.Gray
                ))
        }
    }
}

@Composable
fun DeivisJLItem(modifier: Modifier = Modifier) {

}