package com.example.nav3.screen1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun Screen1(onNavigate: ()->Unit) {
    val viewModel = viewModel { Screen1ViewModel()}
    val counter by viewModel.counter.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize().background(Color.White), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Screen 1 Counter is $counter")
        Spacer(modifier = Modifier.height(15.dp))
        Button(onClick = viewModel::increaseCounter) {
            Text("Increase Counter ")
        }
        Spacer(modifier = Modifier.height(15.dp))
        Button(onClick = onNavigate) {
            Text("Go to second Screen 2")
        }
    }
}

@Preview
@Composable
private fun Screen1Preview() {
    Screen1{}
}