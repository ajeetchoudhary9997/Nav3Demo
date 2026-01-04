package com.example.nav3.navigations

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface MyRoutes : NavKey {
    @Serializable
    data object Auth : MyRoutes {
        @Serializable
        data object Login : MyRoutes

        @Serializable
        data object Register : MyRoutes
    }

    @Serializable
    data object Main : MyRoutes {

        @Serializable
        data object Home : MyRoutes

        @Serializable
        data object Chat : MyRoutes

        @Serializable
        data object Settings : MyRoutes
    }
}