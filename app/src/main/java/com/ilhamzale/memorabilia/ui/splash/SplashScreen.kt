package com.ilhamzale.memorabilia.ui.splash

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilhamzale.memorabilia.R
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: SplashViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scale = remember { androidx.compose.animation.core.Animatable(0f) }
    
    // Detect dark mode from current theme
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val logoRes = if (isDarkTheme) R.drawable.logo_outline else R.drawable.logo

    // Handle navigation based on state
    LaunchedEffect(uiState) {
        when (uiState) {
            is SplashUiState.NavigateToLogin -> onNavigateToLogin()
            is SplashUiState.NavigateToHome -> onNavigateToHome()
            else -> {}
        }
    }

    LaunchedEffect(key1 = true) {
        scale.animateTo(
            targetValue = 1f,
        )
    }

    // Color definitions based on theme
    val backgroundColor = if (isDarkTheme) Color(0xFF0D0D0D) else Color(0xFFFAFAFA)
    val primaryGreen = Color(0xFF4CAF50)
    val secondaryGreen = Color(0xFF81C784)
    val accentGreen = if (isDarkTheme) Color(0xFF2E7D32) else Color(0xFFA5D6A7)
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1C1B1F)
    val subtitleColor = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color(0xFF49454F)
    val progressColor = if (isDarkTheme) secondaryGreen else primaryGreen

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        // Gradient circle decorations
        // Top-right gradient circle
        Canvas(
            modifier = Modifier
                .size(300.dp)
                .offset(x = 100.dp, y = (-80).dp)
                .blur(60.dp)
                .align(Alignment.TopEnd)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        primaryGreen.copy(alpha = if (isDarkTheme) 0.3f else 0.45f),
                        accentGreen.copy(alpha = if (isDarkTheme) 0.15f else 0.3f),
                        Color.Transparent
                    ),
                    center = Offset(size.width / 2, size.height / 2),
                    radius = size.minDimension / 2
                )
            )
        }
        
        // Bottom-left gradient circle
        Canvas(
            modifier = Modifier
                .size(350.dp)
                .offset(x = (-100).dp, y = 120.dp)
                .blur(70.dp)
                .align(Alignment.BottomStart)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        secondaryGreen.copy(alpha = if (isDarkTheme) 0.25f else 0.2f),
                        primaryGreen.copy(alpha = if (isDarkTheme) 0.1f else 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(size.width / 2, size.height / 2),
                    radius = size.minDimension / 2
                )
            )
        }
        
        // Center-left small accent circle
        Canvas(
            modifier = Modifier
                .size(150.dp)
                .offset(x = (-50).dp, y = (-150).dp)
                .blur(40.dp)
                .align(Alignment.CenterStart)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accentGreen.copy(alpha = if (isDarkTheme) 0.2f else 0.15f),
                        Color.Transparent
                    ),
                    center = Offset(size.width / 2, size.height / 2),
                    radius = size.minDimension / 2
                )
            )
        }

        // Main content
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Logo with soft background
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primaryGreen.copy(alpha = if (isDarkTheme) 0.15f else 0.2f),
                                accentGreen.copy(alpha = if (isDarkTheme) 0.08f else 0.15f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = logoRes),
                    contentDescription = "Logo Aplikasi",
                    modifier = Modifier.size(140.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Memorabilia",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            
            Text(
                text = "Lemari Digital Anda",
                style = MaterialTheme.typography.bodyLarge,
                color = subtitleColor
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            CircularProgressIndicator(
                color = progressColor,
                strokeWidth = 3.dp,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Light Theme")
@Composable
fun PreviewSplashScreen() {
    MemorabiliaTheme(darkTheme = false) {
        SplashScreenContent(isDarkTheme = false)
    }
}

@Preview(showBackground = true, name = "Dark Theme")
@Composable
fun PreviewSplashScreenDark() {
    MemorabiliaTheme(darkTheme = true) {
        SplashScreenContent(isDarkTheme = true)
    }
}

@Composable
private fun SplashScreenContent(isDarkTheme: Boolean) {
    val logoRes = if (isDarkTheme) R.drawable.logo_outline else R.drawable.logo
    val backgroundColor = if (isDarkTheme) Color(0xFF0D0D0D) else Color(0xFFFAFAFA)
    val primaryGreen = Color(0xFF4CAF50)
    val secondaryGreen = Color(0xFF81C784)
    val accentGreen = if (isDarkTheme) Color(0xFF2E7D32) else Color(0xFFA5D6A7)
    val textColor = if (isDarkTheme) Color.White else Color(0xFF1C1B1F)
    val subtitleColor = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color(0xFF49454F)
    val progressColor = if (isDarkTheme) secondaryGreen else primaryGreen

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primaryGreen.copy(alpha = if (isDarkTheme) 0.15f else 0.2f),
                                accentGreen.copy(alpha = if (isDarkTheme) 0.08f else 0.15f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = logoRes),
                    contentDescription = "Logo Aplikasi",
                    modifier = Modifier.size(140.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Memorabilia",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            
            Text(
                text = "Lemari Digital Anda",
                style = MaterialTheme.typography.bodyLarge,
                color = subtitleColor
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            CircularProgressIndicator(
                color = progressColor,
                strokeWidth = 3.dp,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}
