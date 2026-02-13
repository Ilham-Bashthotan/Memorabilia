package com.ilhamzale.memorabilia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.ilhamzale.memorabilia.data.datastore.ThemePreferences
import com.ilhamzale.memorabilia.navigation.AppNavHost
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MemorabiliaApp()
        }
    }
}

@Composable
fun MemorabiliaApp() {
    val systemDarkTheme = isSystemInDarkTheme()
    val themePreferences: ThemePreferences = koinInject()
    val isDarkMode by themePreferences.isDarkMode.collectAsState(initial = systemDarkTheme)
    
    MemorabiliaTheme(darkTheme = isDarkMode) {
        AppNavHost()
    }
}
