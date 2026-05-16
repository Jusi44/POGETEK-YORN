package com.example.helpdeskmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.helpdeskmini.repository.HelpDeskRepository

class HelpDeskViewModelFactory(private val repository: HelpDeskRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HelpDeskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HelpDeskViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
