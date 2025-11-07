package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kreggscode.hungarianalphabets.data.api.ChatMessage
import com.kreggscode.hungarianalphabets.ui.components.AnimatedGradientIconButton
import com.kreggscode.hungarianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.hungarianalphabets.ui.components.PulsingIcon
import com.kreggscode.hungarianalphabets.ui.theme.*
import com.kreggscode.hungarianalphabets.viewmodel.ChatViewModel
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    isDark: Boolean,
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            scope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }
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
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 60.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PulsingIcon(
                    icon = Icons.Default.Send,
                    contentDescription = "AI",
                    tint = HungarianPrimary,
                    size = 32.dp
                )
                Column {
                    Text(
                        text = "Hungarian AI Assistant",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color.White else Color.Black
                    )
                    Text(
                        text = "Ask me anything about Hungarian!",
                        fontSize = 13.sp,
                        color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Messages List
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (messages.isEmpty()) {
                    item {
                        WelcomeMessage(isDark)
                    }
                }
                
                items(messages) { message ->
                    ChatBubble(
                        message = message,
                        isDark = isDark
                    )
                }
                
                if (isLoading) {
                    item {
                        LoadingBubble(isDark)
                    }
                }
            }
            
            // Input Field
            GlassmorphicCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                isDark = isDark
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text(
                                "Ask about Hungarian...",
                                color = if (isDark) Color.White.copy(alpha = 0.5f) else Color.Black.copy(alpha = 0.5f)
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = if (isDark) Color.White else Color.Black,
                            unfocusedTextColor = if (isDark) Color.White else Color.Black,
                            focusedBorderColor = HungarianPrimary,
                            unfocusedBorderColor = if (isDark) Color.White.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.3f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        maxLines = 3
                    )
                    
                    AnimatedGradientIconButton(
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "Send",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        onClick = {
                            if (inputText.isNotBlank()) {
                                viewModel.sendMessage(inputText)
                                inputText = ""
                            }
                        },
                        gradientColors = listOf(HungarianPrimary, HungarianTertiary),
                        size = 48.dp,
                        enabled = inputText.isNotBlank() && !isLoading
                    )
                }
            }
        }
    }
}

@Composable
fun WelcomeMessage(isDark: Boolean) {
    GlassmorphicCard(
        modifier = Modifier.fillMaxWidth(),
        isDark = isDark
    ) {
        Column {
            Text(
                text = "👋 Szia!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = HungarianPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "I'm your Hungarian language assistant! I can help you with:",
                fontSize = 14.sp,
                color = if (isDark) Color.White else Color.Black
            )
            Spacer(modifier = Modifier.height(12.dp))
            listOf(
                "• Alphabet and pronunciation",
                "• Vocabulary and phrases",
                "• Grammar explanations",
                "• Hungarian culture",
                "• Translation help"
            ).forEach { item ->
                Text(
                    text = item,
                    fontSize = 13.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.8f) else Color.Black.copy(alpha = 0.8f)
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
fun ChatBubble(
    message: ChatMessage,
    isDark: Boolean
) {
    val isUser = message.role == "user"
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        GlassmorphicCard(
            modifier = Modifier.widthIn(max = 280.dp),
            isDark = isDark
        ) {
            Text(
                text = message.content,
                fontSize = 14.sp,
                color = if (isDark) Color.White else Color.Black,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun LoadingBubble(isDark: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        GlassmorphicCard(
            modifier = Modifier.width(100.dp),
            isDark = isDark
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) {
                    PulsingIcon(
                        icon = Icons.Default.Send,
                        contentDescription = null,
                        tint = HungarianPrimary,
                        size = 8.dp
                    )
                }
            }
        }
    }
}
