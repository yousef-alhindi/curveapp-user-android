package com.fluper.curve_user_android.ui.recentsearch

import android.app.Activity
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.SharedPreference

@Composable
fun AccountScreen (context:Activity){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Logout", fontSize = 18.sp, fontFamily = FontFamily(Font(R.font.montserrat_semibold)), modifier = Modifier.clickable {
                                                                                                                                         SharedPreference.get(context).isLogin=false
            context.startActivity(Intent(context,NumberLoginActivity::class.java))
            context.finishAffinity()

        }, color = Color.Red, textAlign = TextAlign.Center)

    }
}