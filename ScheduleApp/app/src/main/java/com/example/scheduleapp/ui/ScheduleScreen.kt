package com.example.scheduleapp.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.scheduleapp.data.model.Game
import com.example.scheduleapp.data.model.Team
import com.example.scheduleapp.viewmodel.ScheduleViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel = hiltViewModel()) {
    val state = viewModel.state.collectAsState().value

    Scaffold(
        topBar = {
            ScheduleTopBar(onMenuClick = { /* TODO: open drawer */ })
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when {
                state.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Loading...", color = Color.Black, fontSize = 14.sp)
                    }
                }
                state.error.isNotBlank() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Error: ${state.error}", color = Color.Black, fontSize = 14.sp)
                    }
                }
                else -> {
                    val schedule = state.schedule!!
                    val teamTriCode = schedule.Team.TriCode.lowercase()
                    val teamLogoUrl =
                        "https://s3.amazonaws.com/yc-app-resources/nfl/logos/nfl_${teamTriCode}_light.png"

                    LazyColumn {
                        schedule.GameSection.forEach { section ->
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(40.dp)
                                        .background(Color(0xFFE0E0E0))
                                ) {
                                    Text(
                                        text = section.Heading,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black,
                                        modifier = Modifier.align(Alignment.Center)
                                    )
                                }
                            }
                            section.Game.forEach { game ->
                                item {
                                    GameItem(game, schedule.Team, teamLogoUrl)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleTopBar(onMenuClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0xFF004C54))
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = Color.White
                )
            }

            Text(
                text = "SCHEDULE",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = null,
                    tint = Color.Transparent
                )
            }
        }
    }
}



@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun GameItem(game: Game, team: Team, teamLogoUrl: String) {
    val isBye = game.Type == "B"
    val isFinal = game.Type == "F"
    val isScheduled = game.Type == "S"
    val opponent = game.Opponent
    val opponentTriCode = opponent?.TriCode?.lowercase() ?: ""
    val opponentLogoUrl = "https://s3.amazonaws.com/yc-app-resources/nfl/logos/nfl_${opponentTriCode}_light.png"
    val isHome = game.IsHome ?: false

    val awayLogo = if (isHome) opponentLogoUrl else teamLogoUrl
    val homeLogo = if (isHome) teamLogoUrl else opponentLogoUrl
    val awayScore = game.AwayScore ?: ""
    val homeScore = game.HomeScore ?: ""

    val awayName = if (isHome) opponent?.Name ?: "" else team.Name
    val homeName = if (isHome) team.Name else opponent?.Name ?: ""
    val awayFullName = if (isHome) opponent?.FullName ?: "" else team.FullName
    val homeFullName = if (isHome) team.FullName else opponent?.FullName ?: ""

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 200.dp)
    ) {
        if (isBye) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "BYE",
                    fontSize = 40.sp,
                    color = Color(0xFF808080)
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    awayName.uppercase(),
                    fontSize = 24.sp,
                    color = Color(0xFF000000),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    homeName.uppercase(),
                    fontSize = 24.sp,
                    color = Color(0xFF000000),
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                AsyncImage(
                    model = awayLogo,
                    contentDescription = awayFullName,
                    modifier = Modifier.size(48.dp)
                )
                Text(
                    if (isHome) "VS" else "@",
                    fontSize = 24.sp,
                    color = Color(0xFF808080),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                AsyncImage(
                    model = homeLogo,
                    contentDescription = homeFullName,
                    modifier = Modifier.size(48.dp)
                )
            }


            if (isFinal) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        awayScore,
                        fontSize = 32.sp,
                        color = Color(0xFF000000)
                    )
                    Text(
                        homeScore,
                        fontSize = 32.sp,
                        color = Color(0xFF000000)
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    game.Date?.Text ?: "",
                    fontSize = 14.sp,
                    color = Color(0xFF000000)
                )

                Text(
                    "Week${game.Label}",
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF808080)
                )

                if (isFinal) {
                    Text(
                        "Final",
                        fontSize = 14.sp,
                        color = Color(0xFF808080)
                    )
                } else if (isScheduled) {
                    val timestamp = game.Date?.Timestamp
                    if (timestamp != null) {
                        val instant = Instant.parse(timestamp)
                        val local = instant.atZone(ZoneId.systemDefault())
                        val formatter = DateTimeFormatter.ofPattern("h:mm a")
                        val time = local.format(formatter)
                        Text(
                            time,
                            fontSize = 14.sp,
                            color = Color(0xFF808080)
                        )
                    }
                }
            }

            game.TV?.let { tv ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        tv,
                        fontSize = 14.sp,
                        color = Color(0xFF808080)
                    )
                }
            }
        }
    }
}