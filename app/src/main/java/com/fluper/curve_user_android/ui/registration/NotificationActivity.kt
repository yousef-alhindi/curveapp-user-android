package com.fluper.curve_user_android.ui.registration

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.ui.login.LanguageSelectionActivity
import com.fluper.curve_user_android.ui.registration.ui.login.RoundedButton
import com.fluper.curve_user_android.util.setWHiteStatusBar

class NotificationActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setWHiteStatusBar()
        setContent {

                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                ) {
                    NotificationScreen()
                }
            }

    }


    @RequiresApi(Build.VERSION_CODES.O)
    @Preview
    @Composable
    fun NotificationScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val switchState = remember { mutableStateOf(true) }
            val context = LocalContext.current

            Spacer(modifier = Modifier.height(50.dp))
            Image(
                painter = painterResource(id = R.drawable.splash_logo),
                contentDescription = null,
                modifier = Modifier.size(150.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = stringResource(R.string.permission_required),
                    modifier = Modifier
                        .paddingFromBaseline(top = 32.dp, bottom = 5.dp)
                        .padding(20.dp),
                    fontSize = 22.sp,
                    style = androidx.compose.ui.text.TextStyle(lineHeight = 10.sp),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                )
                Text(
                    text = stringResource(R.string.allow_this_to_continue_your_seamless_experience_with),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = Color(0XFF9D9D9D)
                )
                Spacer(modifier = Modifier.height(0.dp))

                Text(
                    text = stringResource(R.string.curve_1),
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    color = Color(0xFF33BD8C)

                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.notification),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = stringResource(R.string.notification_title),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = stringResource(R.string.notification_description),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    val switchState = remember { mutableStateOf(true) }  // Initially true (ON)

                    /* Switch(
                    checked = switchState.value,
                    modifier = Modifier.height(20.dp),
                    onCheckedChange = { newValue ->
                        switchState.value = newValue  // Update the state
                        Toast.makeText(
                            context,
                            if (newValue) "Switch is ON" else "Switch is OFF",
                            Toast.LENGTH_SHORT
                        ).show()
                    })*/
                    var isCheck by remember { mutableStateOf(false) }
                    Image(painter = if (isCheck) painterResource(id = R.drawable.toggle_active) else painterResource(
                        id = R.drawable.toggle_inactive
                    ), contentDescription = "",
                        modifier = Modifier.clickable(indication = null,
                            interactionSource = remember { MutableInteractionSource() }) {
                            isCheck = !isCheck
                            if (isCheck){
                                checkNotificationPermissions()
                            }
                        })

                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.location),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = stringResource(R.string.location), style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = stringResource(R.string.location_description),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    val switchState1 = remember { mutableStateOf(true) }  // Initially true (ON)

                    /*  Switch(
                    checked = switchState1.value,
                    modifier = Modifier
                        .height(20.dp)
                        .wrapContentHeight(),
                    onCheckedChange = { newValue ->
                        switchState1.value = newValue  // Update the state
                        Toast.makeText(
                            context,
                            if (newValue) "Switch is ON" else "Switch is OFF",
                            Toast.LENGTH_SHORT
                        ).show()
                    })*/
                    var isCheck by remember { mutableStateOf(false) }
                    Image(painter = if (isCheck) painterResource(id = R.drawable.toggle_active) else painterResource(
                        id = R.drawable.toggle_inactive
                    ), contentDescription = "",
                        modifier = Modifier.clickable(indication = null,
                            interactionSource = remember { MutableInteractionSource() }) {
                            isCheck = !isCheck
                            if (isCheck){
                                checkLocationPermissions()
                            }
                        })

                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    RoundedButton(
                        onClick = {
                            //LanguageSelection()
                            //Log.e("tag","yyy")
                            val intent = Intent(context, LanguageSelectionActivity::class.java)
                            context.startActivity(intent)
                        },
                        buttonText = stringResource(R.string.allow)
                    )
                }

            }


        }
    }

    fun ComponentActivity.checkNotificationPermissions() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED)
            {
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
            ) != PackageManager.PERMISSION_GRANTED)||
                ((ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED))
                )
            {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.ACCESS_COARSE_LOCATION,
                        Manifest.permission.ACCESS_FINE_LOCATION,
                    ),
                    222
                )

            }


    }
}


