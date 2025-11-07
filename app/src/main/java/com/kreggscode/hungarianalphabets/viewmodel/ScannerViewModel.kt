package com.kreggscode.hungarianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.hungarianalphabets.data.api.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _detectedObject = MutableStateFlow<String?>(null)
    val detectedObject: StateFlow<String?> = _detectedObject
    
    private val _hungarianTranslation = MutableStateFlow<String?>(null)
    val hungarianTranslation: StateFlow<String?> = _hungarianTranslation
    
    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning
    
    fun scanObject(objectName: String) {
        viewModelScope.launch {
            _isScanning.value = true
            _detectedObject.value = objectName
            
            try {
                val translation = aiService.translateToHungarian(objectName)
                _hungarianTranslation.value = translation
            } catch (e: Exception) {
                _hungarianTranslation.value = "Translation failed"
            } finally {
                _isScanning.value = false
            }
        }
    }
}
