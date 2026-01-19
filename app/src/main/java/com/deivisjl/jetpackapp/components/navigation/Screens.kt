package com.deivisjl.jetpackapp.components.navigation

import com.deivisjl.jetpackapp.components.navigation.examples.model.SettingModel
import kotlinx.serialization.Serializable

@Serializable
object Login
@Serializable
object Home
@Serializable
data class DetailData(val id:String)
@Serializable
data class Settings(val settingModel: SettingModel)