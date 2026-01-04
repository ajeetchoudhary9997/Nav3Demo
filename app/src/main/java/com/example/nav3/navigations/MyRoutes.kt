package com.example.nav3.navigations

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface MyRoutes : NavKey {
    @Serializable
    data object Auth : MyRoutes, NavKey {
        @Serializable
        data object Login : MyRoutes, NavKey

        @Serializable
        data object Register : MyRoutes, NavKey
    }

    @Serializable
    data object Main : MyRoutes, NavKey {

        @Serializable
        data object Home : MyRoutes, NavKey

        @Serializable
        data object Settings : MyRoutes, NavKey
    }
}