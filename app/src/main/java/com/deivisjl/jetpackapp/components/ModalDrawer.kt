package com.deivisjl.jetpackapp.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.deivisjl.jetpackapp.components.model.DrawerItem
import kotlinx.coroutines.launch

@Composable
fun MyModalDrawer(drawerState: DrawerState, content: @Composable () -> Unit) {
    //val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    //val scope = rememberCoroutineScope ()
    val myItems = listOf(
        DrawerItem(title = "Home", icon = Icons.Default.Home, notification = 3),
        DrawerItem(title = "Favorite", icon = Icons.Default.Favorite, notification = 2),
        DrawerItem(title = "Person", icon = Icons.Default.Person, notification = 0)
    )
    var selectedIndex = rememberSaveable() { mutableIntStateOf(0) }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerShape = RoundedCornerShape(
                    topEndPercent = 16,
                    bottomEndPercent = 16,
                    bottomStartPercent = 50
                )
            ) {
                Spacer(Modifier.height(24.dp))

                myItems.forEachIndexed { index, drawerItem ->
                    NavigationDrawerItem(
                        label = { Text(drawerItem.title) },
                        selected = selectedIndex.value == index,
                        onClick = { selectedIndex.value = index},
                        icon = { Icon(imageVector = drawerItem.icon, contentDescription = "") },
                        badge = {
                            if(drawerItem.notification > 0)
                            {
                                Badge { Text(drawerItem.notification.toString()) }
                            }
                        },
                        shape = RoundedCornerShape(0),
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = Color.Red
                        )
                    )
                }
            }
        },
        scrimColor = Color.Red.copy(alpha = 0.6f)
    ) { }
}