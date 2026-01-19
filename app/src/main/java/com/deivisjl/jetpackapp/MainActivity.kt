package com.deivisjl.jetpackapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.deivisjl.jetpackapp.components.MyFAB
import com.deivisjl.jetpackapp.components.MyModalDrawer
import com.deivisjl.jetpackapp.components.MyNavigationBar
import com.deivisjl.jetpackapp.components.MyNetworkImage
import com.deivisjl.jetpackapp.components.MyTopAppBar
import com.deivisjl.jetpackapp.components.layout.ConstraintChain
import com.deivisjl.jetpackapp.components.layout.MyAdvancedConstraintLayout
import com.deivisjl.jetpackapp.components.layout.MyBasicConstraintLayout
import com.deivisjl.jetpackapp.components.layout.MyBox
import com.deivisjl.jetpackapp.components.layout.MyColumn
import com.deivisjl.jetpackapp.components.layout.MyExercise1
import com.deivisjl.jetpackapp.components.layout.MyRow
import com.deivisjl.jetpackapp.components.state.MyState
import com.deivisjl.jetpackapp.components.text.MyTextFieldParent
import com.deivisjl.jetpackapp.ui.theme.JetpackAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackAppTheme {

                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                var snackbarHostState = rememberSaveable() { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                MyModalDrawer(drawerState) {
                    Scaffold(modifier = Modifier.fillMaxSize(),
                        topBar = { MyTopAppBar(){ scope.launch { drawerState.open() } } },
                        snackbarHost = {SnackbarHost(hostState = snackbarHostState)},
                        floatingActionButton = { MyFAB() },
                        bottomBar = { MyNavigationBar() }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier.fillMaxSize().padding(innerPadding),
                            contentAlignment = Alignment.Center
                        ){
                            Text("Esta es mi screen", modifier = Modifier.clickable(){
                                scope.launch {
                                    val result = snackbarHostState.showSnackbar("Ejemplo", actionLabel = "Deshacer")

                                    if(result == SnackbarResult.ActionPerformed)
                                    {}
                                    else
                                    {}
                                }
                            })
                        }
                    }
                    //Scaffold
                }
            }
        }
    }
}