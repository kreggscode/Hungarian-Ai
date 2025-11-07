package com.kreggscode.hungarianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.hungarianalphabets.data.api.ChatMessage
import com.kreggscode.hungarianalphabets.data.api.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    fun sendMessage(userMessage: String) {
        viewModelScope.launch {
            // Add user message
            _messages.value = _messages.value + ChatMessage("user", userMessage)
            _isLoading.value = true
            
            try {
                // Get AI response
                val response = aiService.chat(userMessage, _messages.value)
                _messages.value = _messages.value + ChatMessage("assistant", response)
            } catch (e: Exception) {
                _messages.value = _messages.value + ChatMessage(
                    "assistant",
                    "Sorry, I encountered an error. Please try again."
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
}
