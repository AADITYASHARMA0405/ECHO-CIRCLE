package com.echo.circle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.echo.circle.ui.theme.*
import com.echo.circle.ui.viewmodel.MusicViewModel

@Composable
fun ProfileScreen(viewModel: MusicViewModel) {
    val currentUser by viewModel.currentUser.collectAsState()
    
    // For demo purposes, if no user, show a placeholder
    val name = currentUser?.name ?: "Music Enthusiast"
    val tagline = currentUser?.tagline ?: "Finding your rhythm..."
    val dna = currentUser?.tasteDNA ?: emptyMap()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Taste DNA",
            style = Typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = Color.White,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Your musical signature",
            style = Typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        // DNA Visualization (Clean progress bars)
        dna.entries.forEach { (genre, count) ->
            Column(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = genre.uppercase(),
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "${(count * 10)}%",
                        color = AccentGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = (count.toFloat() / 10f).coerceAtMost(1f),
                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                    color = AccentGold,
                    trackColor = Color.White.copy(alpha = 0.05f)
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = name,
            style = Typography.titleLarge,
            color = Color.White
        )
        Text(
            text = tagline,
            color = AccentGold,
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
