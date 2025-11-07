package com.kreggscode.hungarianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.hungarianalphabets.data.model.HungarianWord
import com.kreggscode.hungarianalphabets.data.repository.HungarianRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VocabularyViewModel @Inject constructor(
    private val repository: HungarianRepository
) : ViewModel() {
    
    private val _vocabulary = MutableStateFlow<List<HungarianWord>>(emptyList())
    val vocabulary: StateFlow<List<HungarianWord>> = _vocabulary
    
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories
    
    init {
        loadVocabulary()
    }
    
    private fun loadVocabulary() {
        viewModelScope.launch {
            _vocabulary.value = repository.getVocabulary()
            _categories.value = repository.getCategories()
        }
    }
}
