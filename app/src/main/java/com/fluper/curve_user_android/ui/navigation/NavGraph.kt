package com.fluper.curve_user_android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.ui.registration.LanguageSelection
import com.fluper.curve_user_android.ui.registration.LoginActivity
import com.fluper.curve_user_android.ui.registration.NotificationActivity
import com.fluper.curve_user_android.ui.registration.SplashScreen
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity


@Composable
fun SetupNavGraph(
    startDestination: String,
    navController: NavHostController) {

    NavHost(
        startDestination = startDestination,
        navController = navController
    ) {

        splashscreenroute(navigateToNotification = {
        navController.navigate(Screen.NotificationScreen.route)
        })
        notificationroute(navigateToLanguageScreen ={
            navController.navigate(Screen.LanguageScreen.route)
        })
        languageselectionroute(navigateToLoginScreen ={
            navController.navigate(Screen.LoginScreen.route)
        })


    }
}



fun NavGraphBuilder.splashscreenroute(navigateToNotification: () -> Unit ) {
    composable(route = Screen.SplashScreen.route){
      val context = LocalContext.current
      // SplashScreen( navigateToNotification = navigateToNotification , context = context)
    }
}
fun NavGraphBuilder.notificationroute(navigateToLanguageScreen: () -> Unit) {
    composable(route = Screen.NotificationScreen.route) {
        val context = LocalContext.current
        startActivity(context,LoginActivity::class)
       // NotificationScreen(navigateToLanguageScreen = navigateToLanguageScreen , context = context)
    }
}


fun NavGraphBuilder.languageselectionroute(navigateToLoginScreen: () -> Unit ) {
    composable(route = Screen.LanguageScreen.route){
       val context = LocalContext.current
      // LanguageSelection(context)
    }
}
