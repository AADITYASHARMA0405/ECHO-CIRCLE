package com.echo.circle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.echo.circle.data.model.Song
import com.echo.circle.ui.theme.*
import com.echo.circle.ui.viewmodel.MusicViewModel
import com.echo.circle.ui.components.MusicVisualizer

@Composable
fun HomeScreen(viewModel: MusicViewModel) {
    val songs by viewModel.songs.collectAsState()
    val moods = listOf("All", "Happy", "Chill", "Hype", "Sad", "Focus")
    var selectedMood by remember { mutableStateOf("All") }

    val filteredSongs = remember(songs, selectedMood) {
        if (selectedMood == "All") songs else songs.filter { it.mood == selectedMood }
    }

    LaunchedEffect(Unit) {
        viewModel.loadSongs()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "For You",
            style = Typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = Color.White,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Discover your next favorite track",
            style = Typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Mood Filter Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            items(moods) { mood ->
                FilterChip(
                    selected = selectedMood == mood,
                    onClick = { selectedMood = mood },
                    label = { Text(mood) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AccentGold,
                        selectedLabelColor = Color.Black,
                        containerColor = CardBackground,
                        labelColor = Color.Gray
                    )
                )
            }
        }

        // Song List
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(filteredSongs) { song ->
                SongCard(song, onLikeClick = { viewModel.likeSong(song.id) })
            }
        }
    }
}

@Composable
fun SongCard(song: Song, onLikeClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground.copy(alpha = 0.6f) // Glass effect
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = song.title,
                    style = Typography.bodyLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.2.sp
                    ),
                    color = Color.White
                )
                Text(
                    text = song.artist,
                    style = Typography.bodyMedium,
                    color = Color.Gray.copy(alpha = 0.8f),
                    modifier = Modifier.padding(top = 2.dp)
                )
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    song.genres.take(2).forEach { genre ->
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = AccentGold.copy(alpha = 0.1f),
                            modifier = Modifier.padding(end = 6.dp)
                        ) {
                            Text(
                                text = genre.uppercase(),
                                color = AccentGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
            
            // Re-styled Visualizer
            MusicVisualizer(
                modifier = Modifier
                    .height(20.dp)
                    .padding(horizontal = 12.dp),
                barCount = 3
            )

            IconButton(
                onClick = onLikeClick,
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = Color.White.copy(alpha = 0.3f)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Like",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
