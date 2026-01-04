package com.example.nav3.utils

import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface MyRoutes: NavKey {
    @Serializable
    data object Screen1: MyRoutes, NavKey

    @Serializable
    data object Screen2: MyRoutes, NavKey
}