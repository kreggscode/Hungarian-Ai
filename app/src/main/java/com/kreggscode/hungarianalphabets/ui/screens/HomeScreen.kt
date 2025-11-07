package com.kreggscode.hungarianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kreggscode.hungarianalphabets.ui.components.*
import com.kreggscode.hungarianalphabets.ui.theme.*

@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 60.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🇭🇺 Learn Hungarian",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color.White else Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Master the beautiful Hungarian language",
                        fontSize = 16.sp,
                        color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Stats Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        icon = Icons.Default.TextFields,
                        title = "Letters",
                        value = "44",
                        iconColor = HungarianPrimary,
                        isDark = isDark,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        icon = Icons.Default.Book,
                        title = "Words",
                        value = "60+",
                        iconColor = HungarianSecondary,
                        isDark = isDark,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // Quick Actions
            item {
                Text(
                    text = "Quick Actions",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        icon = Icons.Default.CameraAlt,
                        title = "Scan Object",
                        description = "Translate with camera",
                        gradientColors = listOf(HungarianPrimary, HungarianTertiary),
                        onClick = { onNavigate("scanner") },
                        isDark = isDark,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        icon = Icons.Default.Chat,
                        title = "AI Chat",
                        description = "Ask anything",
                        gradientColors = listOf(HungarianSecondary, HungarianAccent),
                        onClick = { onNavigate("chat") },
                        isDark = isDark,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // Learning Categories
            item {
                Text(
                    text = "Learning Categories",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            val categories = listOf(
                CategoryItem(
                    icon = Icons.Default.TextFields,
                    title = "Hungarian Alphabets",
                    description = "Learn all 44 letters with pronunciation",
                    route = "alphabets",
                    color = HungarianPrimary
                ),
                CategoryItem(
                    icon = Icons.Default.Book,
                    title = "Vocabulary",
                    description = "Essential words and phrases",
                    route = "vocabulary",
                    color = HungarianSecondary
                ),
                CategoryItem(
                    icon = Icons.Default.MenuBook,
                    title = "Basic Grammar",
                    description = "Understanding Hungarian structure",
                    route = "grammar",
                    color = HungarianTertiary
                ),
                CategoryItem(
                    icon = Icons.Default.Restaurant,
                    title = "Hungarian Cuisine",
                    description = "Food vocabulary and culture",
                    route = "cuisine",
                    color = HungarianAccent
                ),
                CategoryItem(
                    icon = Icons.Default.Public,
                    title = "Hungarian Culture",
                    description = "Traditions and customs",
                    route = "culture",
                    color = HungarianPrimary
                )
            )
            
            items(categories) { category ->
                CategoryCard(
                    item = category,
                    onClick = { onNavigate(category.route) },
                    isDark = isDark
                )
            }
        }
    }
}

data class CategoryItem(
    val icon: ImageVector,
    val title: String,
    val description: String,
    val route: String,
    val color: Color
)

@Composable
fun QuickActionCard(
    icon: ImageVector,
    title: String,
    description: String,
    gradientColors: List<Color>,
    onClick: () -> Unit,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    GlassmorphicCardWithGradient(
        modifier = modifier.height(120.dp),
        isDark = isDark,
        gradientColors = gradientColors,
        onClick = onClick
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            PulsingIcon(
                icon = icon,
                contentDescription = title,
                tint = gradientColors.first(),
                size = 32.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else Color.Black
            )
            Text(
                text = description,
                fontSize = 11.sp,
                color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun CategoryCard(
    item: CategoryItem,
    onClick: () -> Unit,
    isDark: Boolean,
    modifier: Modifier = Modifier
) {
    GlassmorphicCard(
        modifier = modifier.fillMaxWidth(),
        isDark = isDark,
        onClick = onClick
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = item.color,
                modifier = Modifier.size(40.dp)
            )
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.description,
                    fontSize = 13.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                )
            }
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Navigate",
                tint = if (isDark) Color.White.copy(alpha = 0.5f) else Color.Black.copy(alpha = 0.5f),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
