package com.fluper.curve_user_android.ui.uat

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.drawable.Icon
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Colors
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.Localization.LocaleHelper
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.LoginActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import kotlin.getValue

class ChangeLanguageActivity : ComponentActivity() {

    private val viewModel: M1ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ChangeLanguageScreen(this) }
    }

    @SuppressLint("UnusedBoxWithConstraintsScope")
    @Composable
    fun ChangeLanguageScreen(context: ChangeLanguageActivity) {
        var selectedIndex by remember {
            mutableStateOf(
                if (SharedPreference.get(this).selectedLanguage == "en") 0 else 1
            )
        }


        val systemUiController = rememberSystemUiController()
        val isDarkTheme = isSystemInDarkTheme()
        SideEffect {
            systemUiController.setStatusBarColor(
                color = Color.White,
                darkIcons = true
            )
        }
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {

            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xffF7F7F7).copy(alpha = .01f))
                        .padding(horizontal = 16.dp, vertical = 13.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.back),
                        contentDescription = "Back Icon",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable {
                                (context as ChangeLanguageActivity).finish()
                            }
                    )

                    Text(
                        text = stringResource(R.string.change_language),
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold))
                        )
                    )
                }

                Spacer(Modifier.height(20.dp))
                Text(
                    text = stringResource(R.string.choose_language),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        color = Color(0xff333333)
                    )
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.please_select_your_preferred_language),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0xff9D9D9D)
                    )
                )
                Spacer(Modifier.height(30.dp))
                listOf(
                    stringResource(R.string.english),
                    stringResource(R.string.arabic)
                ).forEachIndexed { index, language ->

                    SelectableCard(
                        title = language,
                        isSelected = selectedIndex == index,
                        onClick = {
                            val lang = if (index == 0) "en" else "ar"

                            SharedPreference.get(context).selectedLanguage = lang
                            LocaleHelper.setLocale(context, lang)

                            val intent = context.packageManager
                                .getLaunchIntentForPackage(context.packageName)
                            intent?.addFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK or
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                            )
                            context.startActivity(intent)

                            finish()
                        }
                    )

                }


            }
        }
    }

    @Composable
    fun SelectableCard(title: String, isSelected: Boolean, onClick: () -> Unit) {
        androidx.compose.material3.Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .clip(shape = RoundedCornerShape(10.dp))
                .clickable { onClick() },
            colors = CardDefaults.cardColors(
                containerColor =  Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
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
                    modifier = Modifier.size(32.dp)
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(start = 16.dp, end = 16.dp)
                        .weight(1f)
                )


                Column(
                    Modifier
                        .size(20.dp)
                        .clip(RoundedCornerShape(50))
                        .background(if (isSelected) Color(0xff33BD8C) else Color(0xffF6F6F6))
                        .clickable {
                            onClick()
                        }
                ) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Check Icon",
                        tint = Color(0xffffffff),
                        modifier = Modifier
                            .size(18.dp)
                            .padding(2.dp),

                        )
                }
            }
        }
    }

}
