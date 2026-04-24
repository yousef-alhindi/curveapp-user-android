package com.fluper.curve_user_android.ui.registration.ui.login

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.Localization.LocaleHelper
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.response.loginModel.UserRequest
import com.fluper.curve_user_android.ui.registration.LoginActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.setWHiteStatusBar
import com.fluper.curve_user_android.util.showToast

class LanguageSelectionActivity : ComponentActivity() {
    private var pressedTime: Long = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setWHiteStatusBar()

        setContent {

            // A surface container using the 'background' color from the theme
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Color.White
                    )
            ) {
                var context = LocalContext.current
                LanguageSelection(context)
            }
        }


    }

    @SuppressLint("ResourceAsColor")
    @Composable
    fun LanguageSelection(context: Context) {
        var selectedLan by remember { mutableStateOf(0) }

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(100.dp))
            Image(
                painter = painterResource(id = R.drawable.splash_logo),
                contentDescription = null,
                modifier = Modifier.size(150.dp),
            )

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = stringResource(R.string.language_selection),
                    modifier = Modifier
                        .paddingFromBaseline(top = 32.dp, bottom = 8.dp)
                        .padding(20.dp),
                    fontSize = 18.sp,
                    style = androidx.compose.ui.text.TextStyle(lineHeight = 50.sp),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                )
                Text(
                    text = stringResource(R.string.please_select_your_preferred_language),
                    fontSize = 12.sp,
                    style = androidx.compose.ui.text.TextStyle(lineHeight = 50.sp),
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color(0xFF9D9D9D)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier
                        .padding(top = 8.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
                        .fillMaxWidth()
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }) {
                            selectedLan = 0
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 5.dp
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.english_language),
                            contentDescription = "Left Icon",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(32.dp)
                        )

                        Text(
                            text = stringResource(R.string.english),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp)
                                .weight(1f), fontSize = 16.sp
                        )

                        Image(
                            painter = painterResource(id = if (selectedLan == 0) R.drawable.active else R.drawable.inactive),
                            contentDescription = "Right Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .padding(top = 8.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)
                        .fillMaxWidth()
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }) {
                            selectedLan = 1
                        },
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 5.dp
                    ), colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.arabic_language),
                            contentDescription = "Left Icon",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(32.dp)
                        )

                        Text(
                            text = stringResource(R.string.arabic),
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp)
                                .weight(1f), fontSize = 16.sp
                        )

                        Image(
                            painter = painterResource(id = if (selectedLan == 1) R.drawable.active else R.drawable.inactive),
                            contentDescription = "Right Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (selectedLan == 0) SharedPreference.get(context).selectedLanguage =
                            "en" else SharedPreference.get(context).selectedLanguage = "ar"
                        LocaleHelper.setLocale(context, SharedPreference.get(context).selectedLanguage)
                        val intent = Intent(context, LoginActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0XFF33BD8C)
                    ),

                    contentPadding = PaddingValues(10.dp)
                ) {
                    Text(
                        text = stringResource(R.string.submit),
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 5.dp),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium))
                    )
                }

//                Box(
//                    modifier = Modifier.fillMaxWidth(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    RoundedButton(
//                        onClick = {
//                            //  navigateToLoginScreen()
//                            val intent = Intent(context, LoginActivity::class.java)
//                            context.startActivity(intent)
//
//                        },
//                        buttonText = "Submit",
//                    )
//                }

            }
        }
    }

    override fun onBackPressed() {
//        super.onBackPressed()
        exitluncher()
    }

    private fun exitluncher() {
        if (System.currentTimeMillis() - pressedTime > 2000) {
            showToast(getString(R.string.press_again_to_exit_the_app))
            pressedTime = System.currentTimeMillis()
            return
        } else
            moveTaskToBack(true)
    }
}