package com.fluper.curve_user_android.ui.navigation

sealed class Screen(val route: String) {
    object SplashScreen : Screen(route = "splash_screen")
    object NotificationScreen : Screen(route = "notification_screen")
    object LanguageScreen : Screen(route = "language_screen")
    object LoginScreen : Screen(route = "login_screen")

    //  new
//    object OrderDuplicateScreen:Screen(route = "order_duplicate_screen")
//    object RestaurantItemDetailScreen:Screen(route = "restaurant_item_detail_screen")

}