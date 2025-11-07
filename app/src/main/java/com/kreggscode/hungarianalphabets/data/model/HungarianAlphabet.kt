package com.kreggscode.hungarianalphabets.data.model

import kotlinx.serialization.Serializable

@Serializable
data class HungarianAlphabet(
    val letter: String,
    val name: String,
    val pronunciation: String,
    val example: String,
    val exampleTranslation: String,
    val audioGuide: String
)

@Serializable
data class HungarianWord(
    val hungarian: String,
    val english: String,
    val pronunciation: String,
    val category: String,
    val example: String? = null
)

@Serializable
data class HungarianPhrase(
    val hungarian: String,
    val english: String,
    val pronunciation: String,
    val category: String,
    val formality: String = "neutral" // formal, informal, neutral
)

@Serializable
data class GrammarTopic(
    val id: String,
    val title: String,
    val description: String,
    val content: String,
    val examples: List<GrammarExample>
)

@Serializable
data class GrammarExample(
    val hungarian: String,
    val english: String,
    val explanation: String
)

data class CategoryCard(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val route: String
)
