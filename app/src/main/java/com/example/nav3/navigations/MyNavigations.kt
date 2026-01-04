package com.example.nav3.navigations

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.nav3.auth_screens.login.LoginScreen
import com.example.nav3.auth_screens.register.RegisterScreen
import com.example.nav3.screen1.HomeScreen
import com.example.nav3.screen2.SettingsScreen
import com.example.nav3.utils.shared.SharedViewModel


@Composable
fun MainNavigator(modifier: Modifier) {
    val mainBackStack = rememberNavBackStack(MyRoutes.Auth)
//    val sharedViewModel = viewModel { SharedViewModel() }
    NavDisplay(
        modifier = modifier,
        backStack = mainBackStack,
        onBack = { mainBackStack.removeLastOrNull() },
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
    NavDisplay(
        backStack = homeBackStack,
        onBack = { homeBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<MyRoutes.Main.Home> {
                HomeScreen(sharedViewModel) {
                    homeBackStack.add(MyRoutes.Main.Settings)
                }
            }
            entry<MyRoutes.Main.Settings> {
                SettingsScreen(sharedViewModel)
            }
        })
}

