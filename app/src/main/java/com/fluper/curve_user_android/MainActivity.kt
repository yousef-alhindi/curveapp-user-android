package com.fluper.curve_user_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.ui.navigation.Screen
import com.fluper.curve_user_android.ui.navigation.SetupNavGraph
import com.fluper.curve_user_android.ui.theme.Curve_User_androidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
        Curve_User_androidTheme {
            val navController = rememberNavController()
            SetupNavGraph(
                startDestination = getStartDestination(),
                navController = navController
            )
        }
    }
}


}


private fun getStartDestination(): String {
    return Screen.SplashScreen.route
}
