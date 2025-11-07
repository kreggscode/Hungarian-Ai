package com.kreggscode.hungarianalphabets.data.repository

import android.content.Context
import com.kreggscode.hungarianalphabets.data.model.HungarianAlphabet
import com.kreggscode.hungarianalphabets.data.model.HungarianWord
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HungarianRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val json = Json { ignoreUnknownKeys = true }
    
    fun getAlphabets(): List<HungarianAlphabet> {
        return try {
            val jsonString = context.assets.open("hungarian_alphabets.json")
                .bufferedReader()
                .use { it.readText() }
            json.decodeFromString(jsonString)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    fun getVocabulary(): List<HungarianWord> {
        return try {
            val jsonString = context.assets.open("hungarian_vocabulary.json")
                .bufferedReader()
                .use { it.readText() }
            json.decodeFromString(jsonString)
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    fun getVocabularyByCategory(category: String): List<HungarianWord> {
        return getVocabulary().filter { it.category == category }
    }
    
    fun getCategories(): List<String> {
        return getVocabulary().map { it.category }.distinct()
    }
}
