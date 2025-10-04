package com.jermy.week4_soal

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun Soal1Screen() {
    val dataSource = GameDataSource()
    val recommendedGames = dataSource.loadRecommendedGames()
    val newGames = dataSource.loadNewGames()
    val popularGames = dataSource.loadPopularGames()

    val categories = listOf(
        "TOP CHARTS", "ACTION", "PUZZLE", "ADVENTURE",
        "RPG", "CASUAL", "SPORTS", "SIMULATION"
    )

    var selectedCategory by remember { mutableStateOf(0) }
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        TopBar()


        TabRow(selectedTab = selectedTab, onTabSelected = { selectedTab = it })


        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories.size) { index ->
                val title = categories[index]
                Box(
                    modifier = Modifier
                        .clickable { selectedCategory = index }
                        .background(
                            if (selectedCategory == index) Color(0xFF2E7D32) else Color.LightGray,
                            shape = MaterialTheme.shapes.small
                        )
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }


        SectionBox("Recommended for You", recommendedGames)
        SectionBox("New & Updated Games", newGames)
        SectionBox("Popular Games", popularGames)
    }
}

@Composable
fun TopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(85.dp)
            .background(Color(0xFF1B5E20))
    ) {

        Row {
            Box(
                Modifier
                    .height(75.dp)
                    .fillMaxWidth()
                    .padding(top = 25.dp)

                    .padding(horizontal = 10.dp)
                    .background(Color.White)
            ) {
                Row(
                    Modifier
                        .padding(top = 10.dp)
                        .padding(horizontal = 10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Home",
                        tint = Color.Black
                    )
                    Text(
                        text = "  Boogle Play",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Icon(
                        imageVector = Icons.Filled.Mic,
                        contentDescription = "Home",
                        tint = Color.Black
                    )
                }


            }



        }

    }



}

@Composable
fun TabRow(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val tabs = listOf("APPS & GAMES", "MOVIES, MUSIC, BOOKS")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1B5E20))
    ) {
        tabs.forEachIndexed { index, title ->
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onTabSelected(index) }
                    .padding(vertical = 1.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    color = Color.White,
                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                if (selectedTab == index) {
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .fillMaxWidth()
                            .background(Color.White)

                    )
                }
            }
        }
    }
}

@Composable
fun SectionBox(title: String, games: List<GameModel>) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .padding(vertical = 30.dp, horizontal = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(
                    text = "MORE",
                    color = Color(0xFF2E7D32),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(games) { game ->
                    GameCard(game)
                }
            }
        }
    }
}

@Composable
fun GameCard(game: GameModel) {
    val context = LocalContext.current

    val imageId = remember(game.imageRes) {
        context.resources.getIdentifier(game.imageRes, "drawable", context.packageName)
    }

    Column(
        modifier = Modifier.width(120.dp)
    ) {
        if (imageId != 0) {
            Image(
                painter = painterResource(id = imageId),
                contentDescription = game.name,
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
            )
        } else {

            Box(
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text("No Image")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = game.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("⭐ ${game.rating}", fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (game.isRecommended) "FREE" else "PAID",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (game.isRecommended) Color(0xFF2E7D32) else Color.Red
            )
        }
    }
}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun PreviewSoal1() {
    Soal1Screen()
}
