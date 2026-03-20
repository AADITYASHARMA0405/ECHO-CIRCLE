package com.echo.circle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.echo.circle.data.api.RetrofitClient
import com.echo.circle.data.repository.MusicRepository
import com.echo.circle.ui.screens.*
import com.echo.circle.ui.theme.*
import com.echo.circle.ui.viewmodel.MusicViewModel

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val repository = MusicRepository(RetrofitClient.apiService)
        
        setContent {
            EchoCircleTheme {
                val navController = rememberNavController()
                val viewModel: MusicViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return MusicViewModel(repository) as T
                        }
                    }
                )
                var showSplash by remember { mutableStateOf(true) }
                val currentUser by viewModel.currentUser.collectAsState()

                if (showSplash) {
                    SplashScreen(onTimeout = { showSplash = false })
                } else if (currentUser == null) {
                    AuthScreen(viewModel, onAuthSuccess = {
                        // In a real app, this would be handled by the VM after API call
                        // viewModel.login(...)
                        // For demo, we might need a way to set current user in VM
                        navController.navigate("home")
                    })
                } else {
                    Scaffold(
                        bottomBar = {
                            NavigationBar(containerColor = CardBackground) {
                                NavigationBarItem(
                                    selected = navController.currentBackStackEntryAsState().value?.destination?.route == "home",
                                    onClick = { navController.navigate("home") },
                                    icon = { Icon(Icons.Default.Home, "Home") },
                                    label = { Text("Songs") },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = AccentGold, selectedTextColor = AccentGold)
                                )
                                NavigationBarItem(
                                    selected = navController.currentBackStackEntryAsState().value?.destination?.route == "for_you",
                                    onClick = { navController.navigate("for_you") },
                                    icon = { Icon(Icons.Default.Star, "For You") },
                                    label = { Text("For You") },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = AccentGold, selectedTextColor = AccentGold)
                                )
                                NavigationBarItem(
                                    selected = navController.currentBackStackEntryAsState().value?.destination?.route == "profile",
                                    onClick = { navController.navigate("profile") },
                                    icon = { Icon(Icons.Default.Person, "Profile") },
                                    label = { Text("Profile") },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = AccentGold, selectedTextColor = AccentGold)
                                )
                            }
                        }
                    ) { padding ->
                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.padding(padding)
                        ) {
                            composable("home") { HomeScreen(viewModel) }
                            composable("for_you") { ForYouScreen(viewModel) }
                            composable("profile") { ProfileScreen(viewModel) }
                        }
                    }
                }
            }
        }
    }
}
