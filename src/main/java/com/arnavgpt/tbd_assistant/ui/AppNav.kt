package com.arnavgpt.tbd_assistant.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.arnavgpt.tbd_assistant.ui.friends.AddEditFriendScreen
import com.arnavgpt.tbd_assistant.ui.friends.FriendsScreen
import com.arnavgpt.tbd_assistant.ui.home.HomeScreen

sealed class Dest(val route: String, val label: String, val icon: ImageVector) {
    data object Home : Dest("home", "Home", Icons.Default.Cake)
    data object Friends : Dest("friends", "Friends", Icons.Default.Group)
    data object AddFriend : Dest("addFriend", "Add Friend", Icons.Default.Group)
}

@Composable
fun AppNav(userId: String) {
    val nav = rememberNavController()
    val items = listOf(Dest.Home, Dest.Friends)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val current by nav.currentBackStackEntryAsState()
                val currentRoute = current?.destination?.route
                items.forEach { dest ->
                    NavigationBarItem(
                        selected = currentRoute == dest.route,
                        onClick = {
                            nav.navigate(dest.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label = { Text(dest.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = Dest.Home.route, modifier = Modifier.padding(padding)) {
            composable(Dest.Home.route) { HomeScreen(userId = userId) }
            composable(Dest.Friends.route) { FriendsScreen(userId = userId, onAdd = { nav.navigate(Dest.AddFriend.route) }) }
            composable(Dest.AddFriend.route) {
                AddEditFriendScreen(
                    userId = userId,
                    onDone = { nav.popBackStack() }
                )
            }
        }
    }
}
