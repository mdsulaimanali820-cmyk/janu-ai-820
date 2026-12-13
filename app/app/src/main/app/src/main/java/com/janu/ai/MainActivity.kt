package com.janu.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JanuHome() }
    }
}

@Composable
fun JanuHome() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF0E0B1A)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "JANU AI", color = Color.White, fontSize = 32.sp)
    }
}
