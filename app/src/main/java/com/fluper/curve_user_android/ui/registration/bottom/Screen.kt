package com.fluper.curve_user_android.ui.registration.bottom

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector

/*sealed class Screen(val route: String, val icon: ImageVector, val title: String) {
    object Home : Screen("home", Icons.Filled.Home, "Home")
    object Search : Screen("search", Icons.Filled.Search, "Search")
    object Notifications : Screen("notifications", Icons.Filled.Notifications, "Notifications")
    object Profile : Screen("profile", Icons.Filled.AccountCircle, "Profile")
}*/
sealed class Screen(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val activeIcon: ImageVector,
    val title: String
) {
    object Home : Screen("home", "Home", Icons.Outlined.Home, Icons.Filled.Home,"Home")
    object Search : Screen("search", "Search", Icons.Outlined.Search, Icons.Filled.Search,"Home")
    object Notifications : Screen("notifications", "Notifications", Icons.Outlined.Notifications, Icons.Filled.Notifications,"Home")
    object Profile : Screen("profile", "Profile", Icons.Outlined.AccountCircle, Icons.Filled.AccountCircle,"Home")
}
