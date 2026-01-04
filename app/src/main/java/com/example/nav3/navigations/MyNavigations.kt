package com.example.nav3.navigations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.nav3.auth_screens.login.LoginScreen
import com.example.nav3.auth_screens.register.RegisterScreen
import com.example.nav3.screen1.HomeScreen
import com.example.nav3.screen2.ChatScreen
import com.example.nav3.utils.shared.SharedViewModel


@Composable
fun RootNavigator(modifier: Modifier) {
    val mainBackStack = rememberNavBackStack(MyRoutes.Auth)
    NavDisplay(
        modifier = modifier,
        backStack = mainBackStack,
        onBack = {
            mainBackStack.removeLastOrNull()
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<MyRoutes.Auth> {
                AuthNavigator {
                    mainBackStack.remove(MyRoutes.Auth)
                    mainBackStack.add(MyRoutes.Main)
                }
            }
            entry<MyRoutes.Main> {
                HomeNavigator()
            }
        })
}

@Composable
fun AuthNavigator(onHomeNavigate: () -> Unit) {
    val authBackStack = rememberNavBackStack(MyRoutes.Auth.Login)
    val sharedViewModel = viewModel { SharedViewModel() }
    NavDisplay(
        backStack = authBackStack,
        onBack = { authBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<MyRoutes.Auth.Login> {
                LoginScreen(sharedViewModel, onlogin = onHomeNavigate, onRegister = {
                    authBackStack.add(MyRoutes.Auth.Register)
                })
            }
            entry<MyRoutes.Auth.Register> {
                RegisterScreen(sharedViewModel)
            }
        })

}

@Composable
fun HomeNavigator() {
    val homeBackStack = rememberNavBackStack(MyRoutes.Main.Home)
    val sharedViewModel = viewModel { SharedViewModel() }

    Scaffold(bottomBar = {
        MainBottomNavigator(
            selectedKey = homeBackStack.lastOrNull() ?: MyRoutes.Main.Home,
            onKeySelected = { key ->
                if (homeBackStack.lastOrNull() != key) {
                    if (homeBackStack.lastOrNull() in MAIN_BOTTOM_OPTIONS)
                        homeBackStack.removeAt(homeBackStack.lastIndex)
                    homeBackStack.add(key)
                }
            })
    }) { ip ->
        ip
        NavDisplay(
            backStack = homeBackStack,
            onBack = {
                if (homeBackStack.lastOrNull() != MyRoutes.Main.Home) {
                    homeBackStack.removeAt(homeBackStack.lastIndex)
                    homeBackStack.add(MyRoutes.Main.Home)
                } else
                    homeBackStack.removeLastOrNull()
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<MyRoutes.Main.Home> {
                    HomeScreen(sharedViewModel) {
                        if (homeBackStack.lastOrNull() in MAIN_BOTTOM_OPTIONS)
                            homeBackStack.removeAt(homeBackStack.lastIndex)
                        homeBackStack.add(MyRoutes.Main.Settings)
                    }
                }
                entry<MyRoutes.Main.Chat> {
                    ChatScreen(sharedViewModel)
                }
                entry<MyRoutes.Main.Settings> {
                    ChatScreen(sharedViewModel)
                }
            })
    }

}

@Composable
fun MainBottomNavigator(
    selectedKey: NavKey,
    onKeySelected: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {

    NavigationBar(modifier = modifier) {
        MAIN_BOTTOM_OPTIONS.forEach { (key, value) ->
            NavigationBarItem(
                selected = key == selectedKey,
                onClick = { onKeySelected(key) },
                icon = { Icon(if (key == selectedKey) value.selectedIcon else value.unSelectedIcon, value.title) },
                label = { Text(value.title, fontSize = 12.sp) }, modifier = Modifier.background(Color.Red)
            )

        }
    }
}



