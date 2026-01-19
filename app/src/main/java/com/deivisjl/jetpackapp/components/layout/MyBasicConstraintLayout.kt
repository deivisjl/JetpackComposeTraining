package com.deivisjl.jetpackapp.components.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun MyBasicConstraintLayout(modifier: Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val (boxGray, boxRed, boxGreen, boxBlue, boxMagenta, boxCyan, boxDarkGray, boxGrayTwo, boxYellow) = createRefs()

        Box(Modifier.size(150.dp).background(Color.Yellow).constrainAs(boxYellow){
            top.linkTo(boxMagenta.bottom)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
        })

        Box(Modifier.size(75.dp).background(Color.Gray).constrainAs(boxGrayTwo){
            start.linkTo(boxCyan.end)
            top.linkTo(boxDarkGray.top)
            bottom.linkTo(boxDarkGray.bottom)
        })

        Box(Modifier.size(150.dp).background(Color.DarkGray).constrainAs(boxDarkGray){
            bottom.linkTo(boxGreen.top)
            start.linkTo(boxGreen.start)
        })

        Box(Modifier.size(150.dp).background(Color.Cyan).constrainAs(boxCyan){
            bottom.linkTo(boxBlue.top)
            end.linkTo(boxBlue.end)
        })

        Box(Modifier.size(75.dp).background(Color.Gray).constrainAs(boxGray){
            top.linkTo(boxMagenta.bottom)
            start.linkTo(boxMagenta.end)
        })

        Box(Modifier.size(75.dp).background(Color.Red).constrainAs(boxRed){
            top.linkTo(boxMagenta.bottom)
            end.linkTo(boxMagenta.start)
        })

        Box(Modifier.size(75.dp).background(Color.Green).constrainAs(boxGreen){
            bottom.linkTo(boxMagenta.top)
            start.linkTo(boxMagenta.end)
        })

        Box(Modifier.size(75.dp).background(Color.Blue).constrainAs(boxBlue){
            bottom.linkTo(boxMagenta.top)
            end.linkTo(boxMagenta.start)
        })

        Box(Modifier.size(75.dp).background(Color.Magenta).constrainAs(boxMagenta){
            bottom.linkTo(parent.bottom)
            end.linkTo(parent.end)
            top.linkTo(parent.top)
            start.linkTo(parent.start)
        })
    }
}