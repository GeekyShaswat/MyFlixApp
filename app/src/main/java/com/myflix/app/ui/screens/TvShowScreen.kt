package com.myflix.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import com.myflix.app.R
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.myflix.app.data.utils.Utils
import com.myflix.app.ui.components.BottomNavBar
import com.myflix.app.ui.navigation.Screen
import com.myflix.app.ui.viewmodel.TvShowViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TvShowScreen(navController: NavController) {
    val viewModel: TvShowViewModel = koinViewModel()
    val tvShowsState by viewModel.tvShowsState.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val context = LocalContext.current
    val isConnected = Utils.isInternetAvailable(context)

    LaunchedEffect(Unit) {
        viewModel.loadTvShows()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "TV Shows",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(painter = painterResource(R.drawable.arrow_back), "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { index ->
                    selectedTab = index
                    when (index) {
                        0 -> { /* Already on TV Shows */ }
                        1 -> navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                            launchSingleTop = true
                        }
                        2 -> navController.navigate(Screen.Movies.route) {
                            popUpTo(Screen.Home.route)
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            if (isLoading && tvShowsState.isEmpty()) {
                ShimmerMovieList(paddingValues)
            }
            else if (!isConnected) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(R.drawable.error_icon),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = Color.Unspecified
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("No internet connection")
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.loadTvShows()}) {
                            Text("Retry")
                        }
                    }
                }
            }
            else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    val genres = listOf(
                        "Action", "Comedy", "Drama", "Thriller", "Horror",
                        "Sci-Fi", "Romance", "Animation", "Crime", "Fantasy"
                    )

                    genres.forEach { genreName ->
                        item {
                            val shows = tvShowsState[genreName] ?: emptyList()
                            if (shows.isNotEmpty()) {
                                GenreSection(
                                    genreName = genreName,
                                    movies = shows,
                                    navController = navController,
                                    onIconClick = {it ->
                                        viewModel.loadMoreTvShows(it)
                                    }
                                )
                                Spacer(modifier = Modifier.height(24.dp))
                            }
                        }
                    }

                    if (tvShowsState.isEmpty() && !isLoading) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "No TV shows available",
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
            }

            error?.let { errorMessage ->
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp),
                    action = {
                        TextButton(onClick = { viewModel.loadTvShows() }) {
                            Text("Retry")
                        }
                    }
                ) {
                    Text(errorMessage)
                }
            }
        }
    }
}