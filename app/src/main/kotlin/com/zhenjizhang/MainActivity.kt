package com.zhenjizhang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.zhenjizhang.ui.MainScreen
import com.zhenjizhang.ui.SplashScreen
import com.zhenjizhang.ui.theme.ZhenJiZhangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val showHome = remember { mutableStateOf(false) }

            ZhenJiZhangTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (showHome.value) {
                        MainScreen(context = this)
                    } else {
                        SplashScreen(onNavigateToHome = {
                            showHome.value = true
                        })
                    }
                }
            }
        }
    }
}
