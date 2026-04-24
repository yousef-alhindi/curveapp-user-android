package com.fluper.curve_user_android.ui.registration.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fluper.curve_user_android.R

class LoginDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize().background(Color(0XFFFFFFFF)),
            ) {
              LoginDetailUI()

            }
        }
    }

    @Preview
    @Composable
    private fun LoginDetailUI() {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.splash_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(150.dp)
                        .padding(5.dp, 50.dp, 0.dp, 0.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp)) // Add spacing between image and text

            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Just For Instance", fontWeight = FontWeight.Bold)
                Text(text = "This screen is not a part of application just to understand the flow as logically, this screen has been created.",color = Color(0xFF9D9D9D))
                Spacer(modifier = Modifier.height(16.dp)) // Add spacing between text and buttons
                Text(text = "Tap the button to navigate the flow")
            }
            Spacer(modifier = Modifier.height(16.dp)) // Add spacing between text and buttons
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(onClick = { /* Handle button 1 click */ },
                    colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF33BD8C),
                        contentColor =Color(0xFFD7FFF0)
                )) {
                    Text("If mobile number is already registered")
                }

                Button(onClick = { /* Handle button 2 click */ },colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF33BD8C),
                    contentColor =Color(0xFFD7FFF0)
                )) {
                    Text("If new mobile number found")
                    val intent = Intent(this@LoginDetailActivity, ProfileCreationActivity::class.java)
                    startActivity(intent)
                }
            }
        }
    }


}
