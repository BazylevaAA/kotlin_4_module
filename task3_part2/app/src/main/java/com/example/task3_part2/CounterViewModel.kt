package com.example.task3_part2

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf

class CounterViewModel : ViewModel() {

    private val _n = mutableStateOf(0)
    val n: State<Int> = _n

    fun add() {
        _n.value++
    }
}
