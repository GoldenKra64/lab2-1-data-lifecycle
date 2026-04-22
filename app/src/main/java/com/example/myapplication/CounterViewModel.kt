package com.example.myapplication

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.count

class CounterViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    // Usamos SavedStateHandle para que el valor sobreviva incluso a Process Death
    private val _count = savedStateHandle.getStateFlow("counter_key", 0)
    val count = _count

    fun increment() {
        val current = savedStateHandle["counter_key"] ?: 0
        savedStateHandle["counter_key"] = current + 1
    }
}