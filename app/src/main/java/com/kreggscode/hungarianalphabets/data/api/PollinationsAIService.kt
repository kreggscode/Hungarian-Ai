package com.kreggscode.hungarianalphabets.data.api

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val model: String = "openai",
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0, // CRITICAL: Must be 1.0
    val max_tokens: Int = 1000
)

@Serializable
data class ChatChoice(
    val message: ChatMessage
)

@Serializable
data class ChatResponse(
    val choices: List<ChatChoice>
)

@Singleton
class PollinationsAIService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val json = Json { ignoreUnknownKeys = true }
    
    private val systemPrompt = """
        You are a friendly and knowledgeable Hungarian language teacher. 
        Your expertise includes:
        - Hungarian alphabet and pronunciation
        - Hungarian vocabulary and phrases
        - Hungarian grammar and sentence structure
        - Hungarian culture and traditions
        - Hungarian cuisine and food culture
        
        Provide clear, helpful, and encouraging responses. 
        When teaching pronunciation, use phonetic guides.
        When explaining grammar, use simple examples.
        Always be patient and supportive of learners.
    """.trimIndent()
    
    suspend fun chat(userMessage: String, conversationHistory: List<ChatMessage> = emptyList()): String {
        return try {
            val messages = mutableListOf<ChatMessage>()
            
            // Add system prompt
            messages.add(ChatMessage("system", systemPrompt))
            
            // Add conversation history (last 5 messages for context)
            messages.addAll(conversationHistory.takeLast(5))
            
            // Add current user message
            messages.add(ChatMessage("user", userMessage))
            
            val request = ChatRequest(
                model = "openai",
                messages = messages,
                temperature = 1.0, // CRITICAL: Must be 1.0 for Pollinations AI to respond
                max_tokens = 1000
            )
            
            val response: HttpResponse = httpClient.post("https://text.pollinations.ai/openai") {
                contentType(ContentType.Application.Json)
                setBody(Json.encodeToString(ChatRequest.serializer(), request))
            }
            
            val responseText = response.bodyAsText()
            val chatResponse = json.decodeFromString<ChatResponse>(responseText)
            
            chatResponse.choices.firstOrNull()?.message?.content 
                ?: "I'm sorry, I couldn't generate a response. Please try again."
                
        } catch (e: Exception) {
            getFallbackResponse(userMessage)
        }
    }
    
    private fun getFallbackResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        
        return when {
            lowerMessage.contains("hello") || lowerMessage.contains("hi") || lowerMessage.contains("szia") -> {
                "Szia! (Hi!) I'm your Hungarian language assistant. How can I help you learn Hungarian today?"
            }
            lowerMessage.contains("alphabet") || lowerMessage.contains("letter") -> {
                "The Hungarian alphabet has 44 letters, including unique ones like á, é, í, ó, ö, ő, ú, ü, ű. Would you like to learn about specific letters?"
            }
            lowerMessage.contains("pronunciation") || lowerMessage.contains("pronounce") -> {
                "Hungarian pronunciation is quite phonetic! Each letter has a consistent sound. The key is to learn the special letters like 'sz' (s sound), 's' (sh sound), and 'cs' (ch sound)."
            }
            lowerMessage.contains("grammar") -> {
                "Hungarian grammar is unique! It uses cases (like nominative, accusative) and has no grammatical gender. Word order is flexible. What specific grammar topic interests you?"
            }
            lowerMessage.contains("food") || lowerMessage.contains("cuisine") -> {
                "Hungarian cuisine is delicious! Famous dishes include gulyás (goulash), pörkölt (stew), lángos (fried bread), and chimney cake. What would you like to know?"
            }
            lowerMessage.contains("thank") || lowerMessage.contains("köszön") -> {
                "Szívesen! (You're welcome!) Keep practicing, and you'll master Hungarian in no time!"
            }
            else -> {
                "I'm here to help you learn Hungarian! Ask me about the alphabet, vocabulary, grammar, pronunciation, or Hungarian culture. What would you like to know?"
            }
        }
    }
    
    suspend fun translateToHungarian(englishText: String): String {
        return try {
            val prompt = "Translate this to Hungarian: $englishText. Provide only the Hungarian translation, nothing else."
            chat(prompt)
        } catch (e: Exception) {
            "Translation unavailable"
        }
    }
}
