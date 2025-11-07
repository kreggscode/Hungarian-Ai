package com.kreggscode.hungarianalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kreggscode.hungarianalphabets.ui.components.FloatingNavigationBar
import com.kreggscode.hungarianalphabets.ui.screens.*
import com.kreggscode.hungarianalphabets.ui.theme.HungarianAlphabetsAITheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var dataStore: DataStore<Preferences>
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            val scope = rememberCoroutineScope()
            val darkModeKey = booleanPreferencesKey("dark_mode")
            val isDarkMode by dataStore.data
                .map { it[darkModeKey] ?: false }
                .collectAsState(initial = false)
            
            HungarianAlphabetsAITheme(darkTheme = isDarkMode) {
                HungarianApp(
                    isDark = isDarkMode,
                    onToggleTheme = {
                        scope.launch {
                            dataStore.edit { preferences ->
                                preferences[darkModeKey] = !isDarkMode
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun HungarianApp(
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: "home"
    
    // Handle back button to navigate to home
    BackHandler(enabled = currentRoute != "home") {
        navController.navigate("home") {
            popUpTo("home") { inclusive = true }
        }
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.fillMaxSize()
        ) {
            composable("home") {
                HomeScreen(
                    onNavigate = { route -> navController.navigate(route) },
                    isDark = isDark
                )
            }
            
            composable("alphabets") {
                AlphabetsScreen(isDark = isDark)
            }
            
            composable("vocabulary") {
                VocabularyScreen(isDark = isDark)
            }
            
            composable("scanner") {
                ScannerScreen(isDark = isDark)
            }
            
            composable("chat") {
                ChatScreen(isDark = isDark)
            }
            
            composable("grammar") {
                PlaceholderScreen(
                    title = "Grammar",
                    description = "Coming soon! Hungarian grammar lessons.",
                    isDark = isDark
                )
            }
            
            composable("cuisine") {
                PlaceholderScreen(
                    title = "Hungarian Cuisine",
                    description = "Coming soon! Learn about delicious Hungarian food.",
                    isDark = isDark
                )
            }
            
            composable("culture") {
                PlaceholderScreen(
                    title = "Hungarian Culture",
                    description = "Coming soon! Explore Hungarian traditions.",
                    isDark = isDark
                )
            }
        }
        
        // Floating Navigation Bar (hidden on chat screen)
        if (currentRoute != "chat") {
            FloatingNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo("home") { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                isDark = isDark,
                modifier = Modifier.align(androidx.compose.ui.Alignment.BottomCenter)
            )
        }
    }
}

@Composable
fun PlaceholderScreen(
    title: String,
    description: String,
    isDark: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        androidx.compose.material3.Text(
            text = "$title\n\n$description",
            fontSize = 18.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            color = if (isDark) androidx.compose.ui.graphics.Color.White else androidx.compose.ui.graphics.Color.Black
        )
    }
}
