package com.jermy.week4_soal

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jermy.week4_soal.ui.theme.PoppinsTypography

@Composable
fun Soal2Screen() {
    val tabs = listOf("All", "Favorites", "Anxious", "Sleep", "Music")
    var selectedTab by remember { mutableStateOf(0) }


    val recommendedCards = listOf(
        CardItem("Focus", "MEDITATION · 3-10 MIN", R.drawable.being_happy_1, Color(0xFFFFE59D)),
        CardItem("Happiness", "MEDITATION · 3-10 MIN", R.drawable.meditation_1, Color(0xFFAEDFF7))
    )

    MaterialTheme(typography = PoppinsTypography) {
        Scaffold(
            bottomBar = { BottomNavBar() }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F8F8))
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                item {
                    Column {
                        Text("Good Morning, Jennie!", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "We wish you have a good day",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.Gray
                        )
                    }
                }


                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        itemsIndexed(tabs) { index, title ->
                            val isSelected = selectedTab == index
                            TextButton(
                                onClick = { selectedTab = index },
                                colors = ButtonDefaults.textButtonColors(
                                    containerColor = if (isSelected) Color(0xFF3A3A3A) else Color.Transparent,
                                    contentColor = if (isSelected) Color.White else Color.Gray
                                ),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                                )
                            }
                        }
                    }
                }


                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MeditationCard(
                            CardItem("Basics", "COURSE · 3-10 MIN", R.drawable.heart_face, Color(0xFFD0BCFF)),
                            modifier = Modifier.weight(1f),
                            height = 250.dp,
                            showButton = true
                        )
                        MeditationCard(
                            CardItem("Relaxation", "MUSIC · 3-10 MIN", R.drawable.reading_a_book, Color(0xFFFFCBA4)),
                            modifier = Modifier.weight(1f),
                            height = 250.dp,
                            showButton = true
                        )
                    }
                }


                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF333333)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Daily Thought", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("MEDITATION · 3-10 MIN", color = Color.LightGray)
                            }
                            IconButton(onClick = { }) {
                                Icon(
                                    painter = painterResource(id = android.R.drawable.ic_media_play),
                                    contentDescription = "Play",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }


                item {
                    Text("Recommended for you", style = MaterialTheme.typography.titleLarge)
                }


                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(20) { index -> // repeat items to simulate loop
                            val card = recommendedCards[index % recommendedCards.size]
                            MeditationCard(card, width = 160.dp, height = 200.dp, showButton = false)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MeditationCard(
    item: CardItem,
    modifier: Modifier = Modifier,
    width: Dp? = null,
    height: Dp = 220.dp,
    showButton: Boolean
) {
    Card(
        modifier = modifier
            .then(if (width != null) Modifier.width(width) else Modifier.fillMaxWidth())
            .height(height),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = item.bgColor),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(item.title, style = MaterialTheme.typography.titleLarge, color = Color.Black)
            Text(item.subtitle, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
            if (showButton) {
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                    Text("START")
                }
            }
        }
    }
}

@Composable
fun BottomNavBar() {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Bedtime, contentDescription = "Sleep") },
            label = { Text("Bedtime") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.SelfImprovement, contentDescription = "Meditate") },
            label = { Text("Meditate") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.MusicNote, contentDescription = "Music") },
            label = { Text("Music") }
        )
    }
}

data class CardItem(
    val title: String,
    val subtitle: String,
    val imageRes: Int,
    val bgColor: Color
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal2Preview() {
    Soal2Screen()
}
