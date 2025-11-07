package com.kreggscode.hungarianalphabets.ui.screens

import android.Manifest
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.kreggscode.hungarianalphabets.ui.components.AnimatedGradientButton
import com.kreggscode.hungarianalphabets.ui.components.AnimatedGradientIconButton
import com.kreggscode.hungarianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.hungarianalphabets.ui.theme.*
import com.kreggscode.hungarianalphabets.utils.TextToSpeechHelper
import com.kreggscode.hungarianalphabets.viewmodel.ScannerViewModel
import java.util.concurrent.Executors

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ScannerScreen(
    isDark: Boolean,
    modifier: Modifier = Modifier,
    viewModel: ScannerViewModel = hiltViewModel()
) {
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val ttsHelper = remember { TextToSpeechHelper(context) }
    
    val detectedObject by viewModel.detectedObject.collectAsState()
    val hungarianTranslation by viewModel.hungarianTranslation.collectAsState()
    val isScanning by viewModel.isScanning.collectAsState()
    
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
        if (cameraPermissionState.status.isGranted) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header
                Text(
                    text = "Scanner",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black,
                    modifier = Modifier.padding(start = 20.dp, top = 60.dp, bottom = 20.dp)
                )
                
                // Camera Preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 20.dp)
                ) {
                    AndroidView(
                        factory = { ctx ->
                            val previewView = PreviewView(ctx)
                            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                            
                            cameraProviderFuture.addListener({
                                val cameraProvider = cameraProviderFuture.get()
                                val preview = Preview.Builder().build().also {
                                    it.setSurfaceProvider(previewView.surfaceProvider)
                                }
                                
                                val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                                
                                try {
                                    cameraProvider.unbindAll()
                                    cameraProvider.bindToLifecycle(
                                        lifecycleOwner,
                                        cameraSelector,
                                        preview
                                    )
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }, ContextCompat.getMainExecutor(ctx))
                            
                            previewView
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                    
                    // Scan Button Overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 20.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        AnimatedGradientButton(
                            text = if (isScanning) "Scanning..." else "Scan Object",
                            onClick = { viewModel.scanObject("apple") }, // Simulated scan
                            gradientColors = listOf(HungarianPrimary, HungarianTertiary),
                            enabled = !isScanning
                        )
                    }
                }
                
                // Results
                if (detectedObject != null && hungarianTranslation != null) {
                    GlassmorphicCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        isDark = isDark
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "English: $detectedObject",
                                    fontSize = 16.sp,
                                    color = if (isDark) Color.White.copy(alpha = 0.8f) else Color.Black.copy(alpha = 0.8f)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Hungarian: $hungarianTranslation",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HungarianPrimary
                                )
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
                                onClick = { hungarianTranslation?.let { ttsHelper.speak(it) } },
                                gradientColors = listOf(HungarianSecondary, HungarianAccent),
                                size = 48.dp
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(100.dp))
            }
        } else {
            // Permission Request
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📷",
                    fontSize = 64.sp
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Camera Permission Required",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "We need camera access to scan objects and translate them to Hungarian.",
                    fontSize = 14.sp,
                    color = if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(modifier = Modifier.height(32.dp))
                AnimatedGradientButton(
                    text = "Grant Permission",
                    onClick = { cameraPermissionState.launchPermissionRequest() },
                    gradientColors = listOf(HungarianPrimary, HungarianTertiary)
                )
            }
        }
    }
}
