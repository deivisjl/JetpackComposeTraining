package com.deivisjl.jetpackapp.components

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.deivisjl.jetpackapp.R

@Composable
fun MyBadge(modifier: Modifier = Modifier) {
    Badge(contentColor = Color.Red,
        containerColor = Color.Green
    ) {
        Text("4")
    }
}

@Composable
fun MyBadgeBox(modifier: Modifier = Modifier) {
    BadgedBox(modifier = modifier, badge = { MyBadge() }) {
        Icon(painter = painterResource(R.drawable.ic_launcher_background), contentDescription = null)
    }
}