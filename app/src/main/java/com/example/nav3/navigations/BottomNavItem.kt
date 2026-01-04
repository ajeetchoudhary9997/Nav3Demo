package com.example.nav3.navigations

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val selectedIcon: ImageVector,
    val unSelectedIcon: ImageVector,
    val title: String)

val MAIN_BOTTOM_OPTIONS=mapOf(
    MyRoutes.Main.Home to BottomNavItem(Icons.Filled.Home,Icons.Outlined.Home,"Home"),
    MyRoutes.Main.Chat to BottomNavItem(Icons.Filled.Email,Icons.Outlined.Email,"Chat"),
    MyRoutes.Main.Settings to BottomNavItem(Icons.Filled.Settings,Icons.Outlined.Settings,"Setting")
)