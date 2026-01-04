package com.example.nav3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.nav3.navigations.RootNavigator
import com.example.nav3.ui.theme.Nav3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nav3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RootNavigator(Modifier.padding(innerPadding))
                }
            }
        }
    }
}