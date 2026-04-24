package com.fluper.curve_user_android.ui.registration

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.Localization.LocaleHelper
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.orderfood.greenStatusBarApp
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.LanguageSelectionActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class SplashScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            greenStatusBarApp(activity = this, color = Color.White)
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                val context = LocalContext.current
                SplashScreen(context)
            }
        }

        FirebaseApp.initializeApp(this)
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.d("TAG", "Fetching FCM registration token failed", task.exception)
                return@addOnCompleteListener
            }

            // Get new FCM registration token
            val token = task.result
            val deviceToken = token.toString()
            Log.d("TAG", "FCM Token: $deviceToken")
            Log.e("TAG: device token", deviceToken)
        }

    }


    @SuppressLint("NotConstructor")
    @Composable
    fun SplashScreen(context: Context) {
        val alpha = remember {
            Animatable(0f)
        }
        LocaleHelper.setLocale(context, SharedPreference.get(context).selectedLanguage?.ifEmpty { "en" })

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Surface(
                color = Color.White, modifier = Modifier.fillMaxSize()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.splash_logo),
                    contentDescription = "logo_bg",
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 70.dp),
                    alignment = Alignment.Center
                )
            }
            CoroutineScope(Dispatchers.IO).launch {
                delay(3000)
                withContext(Dispatchers.Main) {
                    if (SharedPreference.get(context).isLogin) {
                        val intent = Intent(context, BottomNavigationActivity::class.java)
                        context.startActivity(intent)
                        finishAffinity()
                    } else {
                        if (SharedPreference.get(context).selectedLanguage?.isEmpty() == true) {
                            val intent = Intent(context, LanguageSelectionActivity::class.java)
                            context.startActivity(intent)

                        } else {
                            val intent = Intent(context, NumberLoginActivity::class.java)
                            context.startActivity(intent)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(25.dp))
            Text(
                text = "Let's Travel",
                modifier = Modifier.alpha(alpha.value),
                fontSize = 52.sp,
                fontWeight = FontWeight.Light
            )
        }

    }
}