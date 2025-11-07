package com.kreggscode.hungarianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.hungarianalphabets.data.model.HungarianAlphabet
import com.kreggscode.hungarianalphabets.data.repository.HungarianRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlphabetsViewModel @Inject constructor(
    private val repository: HungarianRepository
) : ViewModel() {
    
    private val _alphabets = MutableStateFlow<List<HungarianAlphabet>>(emptyList())
    val alphabets: StateFlow<List<HungarianAlphabet>> = _alphabets
    
    init {
        loadAlphabets()
    }
    
    private fun loadAlphabets() {
        viewModelScope.launch {
            _alphabets.value = repository.getAlphabets()
        }
    }
}
