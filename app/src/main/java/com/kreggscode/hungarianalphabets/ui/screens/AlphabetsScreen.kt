package com.kreggscode.hungarianalphabets.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.kreggscode.hungarianalphabets.data.model.HungarianAlphabet
import com.kreggscode.hungarianalphabets.ui.components.AnimatedGradientIconButton
import com.kreggscode.hungarianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.hungarianalphabets.ui.theme.*
import com.kreggscode.hungarianalphabets.utils.TextToSpeechHelper
import com.kreggscode.hungarianalphabets.viewmodel.AlphabetsViewModel

@Composable
fun AlphabetsScreen(
    isDark: Boolean,
    modifier: Modifier = Modifier,
    viewModel: AlphabetsViewModel = hiltViewModel()
) {
    val alphabets by viewModel.alphabets.collectAsState()
    val context = LocalContext.current
    val ttsHelper = remember { TextToSpeechHelper(context) }
    
    DisposableEffect(Unit) {
        onDispose {
            ttsHelper.shutdown()
        }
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
                text = "Hungarian Alphabet",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else Color.Black,
                modifier = Modifier.padding(top = 60.dp, bottom = 20.dp)
            )
            
            // Alphabet Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(bottom = 100.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(alphabets) { alphabet ->
                    AlphabetCard(
                        alphabet = alphabet,
                        isDark = isDark,
                        onSpeak = { ttsHelper.speak(alphabet.example) }
                    )
                }
            }
        }
    }
}

@Composable
fun AlphabetCard(
    alphabet: HungarianAlphabet,
    isDark: Boolean,
    onSpeak: () -> Unit
) {
    GlassmorphicCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        isDark = isDark
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Letter
            Text(
                text = alphabet.letter,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = HungarianPrimary
            )
            
            // Pronunciation
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "[${alphabet.pronunciation}]",
                    fontSize = 14.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.8f) else Color.Black.copy(alpha = 0.8f)
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Example
                Text(
                    text = alphabet.example,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isDark) Color.White else Color.Black
                )
                Text(
                    text = alphabet.exampleTranslation,
                    fontSize = 12.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.6f) else Color.Black.copy(alpha = 0.6f)
                )
            }
            
            // Speaker Button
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
                gradientColors = listOf(HungarianPrimary, HungarianTertiary),
                size = 40.dp
            )
        }
    }
}
