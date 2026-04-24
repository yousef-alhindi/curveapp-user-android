package com.fluper.curve_user_android.ui.registration

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.Localization.LocaleHelper
import com.fluper.curve_user_android.ui.registration.ui.login.RoundedButton
import com.fluper.curve_user_android.ui.theme.Curve_User_androidTheme
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToast


class LanguageSelection : ComponentActivity() {
    val sharedPreferences by lazy { SharedPreference.get(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Curve_User_androidTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Color.White
                        )
                ) {
                    val context = LocalContext.current
                    LanguageSelection(context)
                }
            }
        }
    }

    @SuppressLint("NotConstructor")
    @Composable
    fun LanguageSelection(context: Context) {
        var language by remember { mutableStateOf(sharedPreferences.selectedLanguage) }
        var isLangSelection by remember { mutableStateOf(true) }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = com.fluper.curve_user_android.R.drawable.splash_logo),
                contentDescription = null,
                modifier = Modifier.size(150.dp),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = stringResource(com.fluper.curve_user_android.R.string.language_selection),
                    modifier = Modifier
                        .paddingFromBaseline(top = 32.dp, bottom = 8.dp)
                        .padding(20.dp),
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(com.fluper.curve_user_android.R.font.montserrat_bold)),
                )
                Text(
                    text = stringResource(com.fluper.curve_user_android.R.string.please_select_your_preffered_language),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    fontFamily = FontFamily(Font(com.fluper.curve_user_android.R.font.montserrat_regular)),
                    color = Color(0xFF9D9D9D)
                )
                Spacer(modifier = Modifier.height(0.dp))

                /*  Text(
                text = "Curve",
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                fontFamily = FontFamily(Font(com.fluper.curve_user_android.R.font.montserrat_bold)),
                color = Color(com.fluper.curve_user_android.R.color.green)
            )*/

                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 10.dp
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .clickable(
                                onClick = {
                                    isLangSelection = true
                                    showToast("Helo${sharedPreferences.selectedLanguage}")
                                }), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = com.fluper.curve_user_android.R.drawable.english_language),
                            contentDescription = "Left Icon",
                            modifier = Modifier.size(24.dp)
                        )

                        Text(
                            text = stringResource(com.fluper.curve_user_android.R.string.english),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp)
                                .weight(1f)
                        )

                        Image(
                            painter = painterResource(id = com.fluper.curve_user_android.R.drawable.check_box),
                            contentDescription = "Right Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }


                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 10.dp
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .clickable(
                                onClick = {
                                    isLangSelection = false
                                    showToast("Helo${sharedPreferences.selectedLanguage}")
                                }), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = com.fluper.curve_user_android.R.drawable.arabic_language),
                            contentDescription = "Left Icon",
                            modifier = Modifier.size(24.dp)
                        )

                        Text(
                            text = stringResource(com.fluper.curve_user_android.R.string.arabic),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp)
                                .weight(1f)
                        )

                        Image(
                            painter = painterResource(id = com.fluper.curve_user_android.R.drawable.check_box),
                            contentDescription = "Right Icon",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
                ) {
                    RoundedButton(
                        onClick = {

                            if (isLangSelection) {
                                sharedPreferences.selectedLanguage = "en"
                            } else sharedPreferences.selectedLanguage = "ar"
                            LocaleHelper.setLocale(context, sharedPreferences.selectedLanguage)
                            showToast("Helo${sharedPreferences.selectedLanguage}")
                            val intent = Intent(context, LoginActivity::class.java)
                            context.startActivity(intent)
                        },
                        buttonText = stringResource(com.fluper.curve_user_android.R.string.submit),
                    )
                }

            }
        }
    }
}



