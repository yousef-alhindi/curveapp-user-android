package com.fluper.curve_user_android.ui.m10A


import android.content.Context
import android.os.Build.VERSION
import android.os.Build.VERSION_CODES
import android.os.Bundle
import android.text.Html
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection


class Aboutus : ComponentActivity() {
    private val viewModel: M1ViewModel by viewModels()
    private var description = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ContactUsScreen(this@Aboutus) }
    }

    @Composable
    fun ContactUsScreen(contactUs: Context) {

        val systemUiController = rememberSystemUiController()
        val isDarkTheme = isSystemInDarkTheme()
        SideEffect {
            systemUiController.setStatusBarColor(
                color = Color.White,
                darkIcons = true
            )
        }


        LaunchedEffect(key1 = Unit) {
            viewModel.cmsManagement(
                SharedPreference.get(this@Aboutus).accessToken,
                Enums.CMSTYPE.ABOUT_US.type.toString(),
                Enums.CMSTYPE.SERVICE.type.toString()
            )
        }

        val cmsData by viewModel.cmsManagementResponse.observeAsState()
        Log.d("TAG", "ContactUsScreen:Data $cmsData")

        if (cmsData?.data != null) {
            CustomLoader.hideLoader()
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState())
                    .background(color = Color.White),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Top
            ) {



                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .background(color = Color.White)
                        .padding(start = 16.dp, end = 24.dp, top = 0.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                    Image(
                        painter = painterResource(id = R.drawable.back),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .graphicsLayer {
                                scaleX = if (isRtl) -1f else 1f
                            }
                            .clickable { onBackPressed() }
                    )


                    Text(
                        text = stringResource(R.string.about_us),
                        modifier = Modifier.clickable {},
                        color = Color(0xFF333333),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 14.sp
                    )

                    Text(
                        text = "",
                        modifier = Modifier.clickable {},
                        color = Color(0xFFD63636),
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 14.sp
                    )

                }

                /*Image(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    painter = painterResource(id = R.drawable.logo_login),
                    contentDescription = "")*/


                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 24.dp, top = 36.dp, bottom = 20.dp, end = 24.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.onboarding_logo),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize()
                    )
                    Spacer(modifier = Modifier.height(30.dp))

                    AndroidView(factory = { context ->
                        TextView(context).apply {
                            text = Html.fromHtml(
                                cmsData?.data?.description ?: "", Html.FROM_HTML_MODE_COMPACT
                            )
                            setTextColor(android.graphics.Color.BLACK)
                            textSize = 14f
                        }
                    }, modifier = Modifier.fillMaxWidth())

                    Spacer(modifier = Modifier.height(30.dp))

                    MyCustomLayout(
                        icon = R.drawable.term_condition,
                        text = stringResource(R.string.term_conditions),
                        context = contactUs
                    ) {
                        com.fluper.curve_user_android.ui.registration.ui.login.startActivity(
                            contactUs,
                            TermsCondition::class
                        )
                    }

                    MyCustomLayout(
                        icon = R.drawable.privacy_policy,
                        text = stringResource(R.string.privacy_policy),
                        context = contactUs
                    ) {
                        com.fluper.curve_user_android.ui.registration.ui.login.startActivity(
                            contactUs,
                            PrivacyPolicy::class
                        )
                    }
                    MyCustomLayout(
                        icon = R.drawable.contact_us,
                        text = stringResource(R.string.contact_us),
                        context = contactUs
                    ) {
                        com.fluper.curve_user_android.ui.registration.ui.login.startActivity(
                            contactUs,
                            ContactUs::class
                        )
                    }

                }
            }
        } else {
            CustomLoader.showLoader(this)
        }
    }


    @Composable
    fun WebViewScreen(url: String) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.cacheMode = WebSettings.LOAD_DEFAULT
                    webViewClient = WebViewClient()
                    webChromeClient = WebChromeClient()

                    loadUrl(url)
                }
            },
            update = { webView ->
                webView.loadUrl(url)
            }
        )
    }


    @Composable
    fun MyCustomLayout(icon: Int, text: String, context: Context, onClick: () -> Unit = {}) {
        Box(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
                .height(56.dp)
                .background(
                    color = colorResource(id = R.color.white_gray),
                    shape = RoundedCornerShape(10.dp)
                )
                .clip(
                    shape = RoundedCornerShape(10.dp)
                )
                .graphicsLayer(alpha = 1f)
                .clickable {
                    onClick()
                }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl

                Image(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(32.dp)
                        .graphicsLayer {
                            scaleX = if (isRtl) -1f else 1f
                        }
                        .clickable { }
                )


                Text(
                    text = text,
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                        color = colorResource(
                            id = R.color.text_black
                        )
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp)
                )

                Icon(
                    painter = painterResource(id = R.drawable.my_account_forward_ic),
                    contentDescription = "Options"
                )
            }
        }
    }

}

