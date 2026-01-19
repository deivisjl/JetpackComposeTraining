package com.deivisjl.jetpackapp.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.deivisjl.jetpackapp.R

@Composable
fun MyFAB(modifier: Modifier = Modifier) {
    FloatingActionButton(onClick = {}, shape = CircleShape) {
        Icon(painter = painterResource(R.drawable.ic_launcher_background), contentDescription = null)
    }
}