package com.fluper.curve_user_android.ui.registration

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import com.fluper.curve_user_android.Localization.ConvertLanguage
import com.fluper.curve_user_android.Localization.LocaleHelper
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.util.transparentStatusBar
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class LoginActivity : ComponentActivity() {

        override fun attachBaseContext(newBase: Context) {
        val lang = SharedPreference.get(newBase).selectedLanguage ?: "en"
        val context = ConvertLanguage.wrap(newBase, lang)
        super.attachBaseContext(context)
        }
    private var pressedTime: Long = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        transparentStatusBar(this)

        setContent {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)

            ) {
                LoginUi()
            }
        }
        initView()
    }

    private fun initView() {
        checkLocationPermissions()
        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (!task.isSuccessful) {
                return@OnCompleteListener
            }
            // Get new FCM registration token
            val token = task.result
            SharedPreference.get(this).deviceToken = token ?: ""
            val msg = token.toString()
        })

    }

    fun ComponentActivity.checkNotificationPermissions() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.POST_NOTIFICATIONS,
                    ),
                    111
                )

            }

        }
    }

    fun ComponentActivity.checkLocationPermissions() {

        if ((ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED) ||
            ((ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED))
            || ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.POST_NOTIFICATIONS,
                ),
                222
            )

        }
    }

    @SuppressLint("ResourceAsColor")
    @Preview(showSystemUi = true)
    @Composable
    fun LoginUi() {
        val context = LocalContext.current
        val credentialManager = CredentialManager.create(context)
        val coroutineScope = rememberCoroutineScope()

        val scrollState = rememberScrollState()
        Column(

            modifier = Modifier
                .verticalScroll(scrollState)
                .fillMaxSize()
                .background(colorResource(id = R.color.grayish).copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier.padding(vertical = 2.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box {


                    Image(
                        painter = painterResource(id = R.drawable.login_bg),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .height(400.dp),
                        contentScale = ContentScale.Crop
                    )

                }
                Spacer(modifier = Modifier.height(8.dp))
                val text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = Color.Black)) {
                        append(stringResource(R.string.welcome_to))
                    }
                    withStyle(style = SpanStyle(color = Color(0XFF33BD8C))) {
                        append(stringResource(R.string.curve))
                    }
                }
                Text(
                    text = text, fontSize = 24.sp, fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold))
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.",
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)), fontSize = 12.sp,
                    color = Color(0XFF9D9D9D), modifier = Modifier.padding(horizontal = 35.dp)
                )


                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {
                        val intent = Intent(this@LoginActivity, NumberLoginActivity::class.java)
                        startActivity(intent)
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))
                )
                {
                    fun isInputValid(input: String): Boolean {
                        val regex = Regex("^\\d{0,3}(\\.\\d{0,2})?$")
                        return input.matches(regex)
                    }
                    Image(painter = painterResource(id = R.drawable.call), contentDescription = "")
                    Text(
                        text = stringResource(R.string.login_signup_with_phone_number),
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        fontSize = 14.sp,
                        color = Color.White,
                        modifier = Modifier.padding(start = 5.dp, top = 10.dp, bottom = 10.dp)
                    )

                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                        .shadow(
                            elevation = 3.dp,
                            shape = CircleShape
                        )
                ) {
                    Card(
                        elevation = CardDefaults.cardElevation(0.dp), // Set card elevation to 0 to remove inner shadow
                        shape = CircleShape,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Button(
                            onClick = {
                                SharedPreference.get(this@LoginActivity).userExist = false
                                startActivity(
                                    Intent(this@LoginActivity, BottomNavigationActivity::class.java)
                                )
                                finishAffinity()
                            },
                            shape = CircleShape,
                            modifier = Modifier.fillMaxSize(), // Fill the entire Card
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Text(
                                text = getString(R.string.skip),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 14.sp,
                                color = Color(0XFF33BD8C),
                                modifier = Modifier.padding(
                                    start = 5.dp,
                                    top = 10.dp,
                                    bottom = 10.dp
                                )
                            )
                        }
                    }
                }


            }

            // Draw line

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(
                    modifier = Modifier.weight(1f),
                    color = colorResource(id = R.color.grayish),
                    thickness = 1.dp
                )
                Text(
                    text = stringResource(R.string.or),
                    color = colorResource(id = R.color.text_black),
                    modifier = Modifier.padding(horizontal = 8.dp),
                    fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular))
                )
                Divider(
                    modifier = Modifier.weight(1f),
                    color = colorResource(id = R.color.grayish),
                    thickness = 1.dp
                )
            }


            // Horizontal row with three images
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
//                Image(
//                    painter = painterResource(id = R.drawable.apple),
//                    contentDescription = null,
//                    modifier = Modifier.size(60.dp),
//                    contentScale = ContentScale.Crop
//                )
//                Spacer(modifier = Modifier.width(16.dp))
                Image(
                    painter = painterResource(id = R.drawable.google_i),
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            LoginWithGoogle(
                                activity = this@LoginActivity,
                                credentialManager = credentialManager,
                                coroutineScope = coroutineScope
                            )
                        },
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Image(
                    painter = painterResource(id = R.drawable.fb),
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            //fb login handke
                        },
                    contentScale = ContentScale.Crop
                )
            }
        }

    }

    fun LoginWithGoogle(
        activity: ComponentActivity,
        credentialManager: CredentialManager,
        coroutineScope: CoroutineScope
    ) {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId("282100448302-t4c7c90236kr73onqknvnurvna68ik16.apps.googleusercontent.com")
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        coroutineScope.launch {
            try {
                val result = credentialManager.getCredential(
                    request = request,
                    context = activity
                )
                handleGoogleResult(result, activity)

            } catch (e: Exception) {
                Log.e("GoogleLogin", "Sign-In Failed", e)
                Toast.makeText(activity, "Google Sign-In Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun handleGoogleResult(result: GetCredentialResponse, context: Context) {
        val credential = result.credential

        if (credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {
            try {
                val googleCred = GoogleIdTokenCredential.createFrom(credential.data)

                val idToken = googleCred.idToken

            } catch (e: GoogleIdTokenParsingException) {
                Log.e("GoogleLogin", "Invalid ID Token", e)
            }
        } else {
            Log.e("GoogleLogin", "Unexpected Credential Type")
        }
    }

    override fun onBackPressed() {
//        super.onBackPressed()
        exitluncher()
    }

    private fun exitluncher() {
        if (System.currentTimeMillis() - pressedTime > 2000) {
            showToast("Press again to exit the app")
            pressedTime = System.currentTimeMillis()
            return
        } else
            moveTaskToBack(true)
    }
}