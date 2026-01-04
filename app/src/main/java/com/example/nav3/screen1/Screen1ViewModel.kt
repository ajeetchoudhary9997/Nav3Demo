package com.example.nav3.screen1

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class Screen1ViewModel: ViewModel() {
    private val _counter= MutableStateFlow(0)
    val counter=_counter.asStateFlow()


    fun increaseCounter(){
        _counter.value += 1
    }
}