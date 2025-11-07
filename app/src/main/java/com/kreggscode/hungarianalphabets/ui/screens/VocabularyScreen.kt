package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kreggscode.hungarianalphabets.data.model.HungarianWord
import com.kreggscode.hungarianalphabets.ui.components.AnimatedGradientIconButton
import com.kreggscode.hungarianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.hungarianalphabets.ui.theme.*
import com.kreggscode.hungarianalphabets.utils.TextToSpeechHelper
import com.kreggscode.hungarianalphabets.viewmodel.VocabularyViewModel

@Composable
fun VocabularyScreen(
    isDark: Boolean,
    modifier: Modifier = Modifier,
    viewModel: VocabularyViewModel = hiltViewModel()
) {
    val vocabulary by viewModel.vocabulary.collectAsState()
    val categories by viewModel.categories.collectAsState()
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    
    val context = LocalContext.current
    val ttsHelper = remember { TextToSpeechHelper(context) }
    
    DisposableEffect(Unit) {
        onDispose {
            ttsHelper.shutdown()
        }
    }
    
    val filteredVocabulary = if (selectedCategory != null) {
        vocabulary.filter { it.category == selectedCategory }
    } else {
        vocabulary
    }
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = if (isDark) {
                        listOf(DarkBackground, DarkSurface)
                    } else {
                        listOf(LightBackground, LightSurface)
                    }
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            // Header
            Text(
                text = "Vocabulary",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else Color.Black,
                modifier = Modifier.padding(top = 60.dp, bottom = 20.dp)
            )
            
            // Category Filter
            LazyColumn(
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("All") }
                        )
                        categories.take(3).forEach { category ->
                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = { selectedCategory = category },
                                label = { Text(category) }
                            )
                        }
                    }
                }
                
                items(filteredVocabulary) { word ->
                    VocabularyCard(
                        word = word,
                        isDark = isDark,
                        onSpeak = { ttsHelper.speak(word.hungarian) }
                    )
                }
            }
        }
    }
}

@Composable
fun VocabularyCard(
    word: HungarianWord,
    isDark: Boolean,
    onSpeak: () -> Unit
) {
    GlassmorphicCard(
        modifier = Modifier.fillMaxWidth(),
        isDark = isDark
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = word.hungarian,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = HungarianPrimary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = word.english,
                    fontSize = 16.sp,
                    color = if (isDark) Color.White else Color.Black
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = "[${word.pronunciation}]",
                    fontSize = 13.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                )
                
                if (word.example != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = word.example,
                        fontSize = 12.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        color = if (isDark) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.6f)
                    )
                }
            }
            
            AnimatedGradientIconButton(
                icon = {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = "Speak",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                },
                onClick = onSpeak,
                gradientColors = listOf(HungarianSecondary, HungarianAccent),
                size = 48.dp
            )
        }
    }
}
