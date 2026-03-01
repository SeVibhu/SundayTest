package com.example.sundaytest

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

@Composable
fun CustomizeBox(
    modifier: Modifier = Modifier, 
    displayText: String, 
    fontSize: TextUnit
) {
    Box(
        modifier = modifier
            .size(80.dp)
            .background(Color(0xFFE3655D)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = displayText, fontSize = fontSize, fontWeight = FontWeight.Bold)
    }
}