package com.deivisjl.jetpackapp.components.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.isPopupLayout
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.deivisjl.jetpackapp.components.navigation.examples.DetailScreen
import com.deivisjl.jetpackapp.components.navigation.examples.HomeScreen
import com.deivisjl.jetpackapp.components.navigation.examples.LoginScreen
import com.deivisjl.jetpackapp.components.navigation.examples.SettingScreen
import com.deivisjl.jetpackapp.components.navigation.examples.model.SettingModel
import com.deivisjl.jetpackapp.components.navigation.types.createNavType
import com.deivisjl.jetpackapp.components.navigation.types.settingsModelType
import kotlin.reflect.typeOf

@Composable
fun NavigationWrapper() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Login){
        composable<Login>{
            LoginScreen(navigateToDetail = {navController.navigate(Home)})
        }

        composable<Home>{
            HomeScreen(navigateBack = {navController.popBackStack() },
                navigateToDetail = {id -> navController.navigate(DetailData(id = id))})
        }
        composable<DetailData>{ navBackStackEntry ->
            var detail = navBackStackEntry.toRoute<DetailData>()
            DetailScreen(id = detail.id, navigateToSettings = { navController.navigate(Settings(it) )})
        }
        composable<Settings>(typeMap = mapOf(typeOf<SettingModel>() to createNavType<SettingModel>())){ navBackStackEntry ->
            val setting = navBackStackEntry.toRoute<Settings>()

            SettingScreen(setting.settingModel, navigateToHome = {
                navController.navigate(Login)
                //popUpTo<Login>{inclusive = true}
            })
        }
    }
}