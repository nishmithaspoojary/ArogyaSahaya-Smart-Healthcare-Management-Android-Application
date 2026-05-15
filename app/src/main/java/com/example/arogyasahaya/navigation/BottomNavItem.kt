package com.example.arogyasahaya.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {

    object Home : BottomNavItem(
        "main",
        "Home",
        Icons.Default.Home
    )

    object Profile : BottomNavItem(
        "profile",
        "Profile",
        Icons.Default.Person
    )

    object Reminder : BottomNavItem(
        "reminder",
        "Reminder",
        Icons.Default.Notifications
    )

    object Vitals : BottomNavItem(
        "vitals",
        "Vitals",
        Icons.Default.Favorite
    )

    object SOS : BottomNavItem(
        "sos",
        "SOS",
        Icons.Default.Warning
    )
}