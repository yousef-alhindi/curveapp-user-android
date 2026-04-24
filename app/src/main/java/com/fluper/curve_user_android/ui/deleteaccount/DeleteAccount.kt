package com.fluper.curve_user_android.ui.deleteaccount

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.abi.simplecountrypicker.DialogCountryPicker
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.home.response.loginModel.UserRequest
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.viewmodel.M1ViewModel

class DeleteAccount : ComponentActivity() {
    private val viewModel: M1ViewModel by viewModels()
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.setSystemBarsAppearance(
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                )
            } else {
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }

            // Optional: Change the status bar color
            window.statusBarColor = ContextCompat.getColor(this, R.color.white)
            ResetScreenContent(this)
        }
        observer()
    }
    fun observer() {
        viewModel.mResponseSignup.observe(this) { response ->
            // Handle the API response
            if (response.success) {
                // Show successful data
                //  startActivity(Intent(this,LoginDetailActivity::class.java))
                // SharedPreference.get(this).accessToken = response.data?.accessToken.toString()
                Toast.makeText(
                    this,
                    response.message + "",
                    Toast.LENGTH_SHORT
                ).show()
                println("observer otp : ${response.message}, Token: ${response.data.accessToken}")

                SharedPreference.get(this).accessToken= "${response.data.accessToken}"

                val token = SharedPreference.get(this).accessToken
                Log.d("TAG", "DeleeteenContent: $token")

                startActivity(Intent(this, DeleteOTPScreen::class.java),)
            } else {
                // Handle failure
                showToast(response.message)
                println("Failed: ${response.message}")
            }
        }

        viewModel.progress.observe(this){
            if (it){
                CustomLoader.showLoader(this)
            }
            else{
                CustomLoader.hideLoader()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @RequiresApi(Build.VERSION_CODES.Q)
    @Composable
    fun  ResetScreenContent(myContext: Context? = null) {
        var mobileNumber by remember { mutableStateOf(value = "") }
        var countryCode by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 25.dp)
        )
        {
            Image(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .clickable {
                        onBackPressedDispatcher.onBackPressed()
                    },
                painter = painterResource(id = R.drawable.back_btn),
                contentDescription = ""
            )
        }
        Column(
            modifier = Modifier
                .padding(top = 40.dp)
                .fillMaxWidth()
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            var mobileNumber by remember { mutableStateOf(value = "") }
            var password by remember { mutableStateOf(value = "") }
            var countryCode by remember { mutableStateOf("") }

            Image(painter = painterResource(id = R.drawable.splash_logo), contentDescription = "", modifier = Modifier.size(120.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                VerticalSpacer(value = 36)

                Text(
                    text = stringResource(R.string.delete_account),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                    color = colorResource(id = R.color.text_black)
                )

                VerticalSpacer(value = 12)

                Text(
                    text  = stringResource(R.string.verify_your_mobile_number_to_delete_your_account),
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                    color = colorResource(id = R.color.gray_9D9D9D)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp)
                        .background(
                            color = colorResource(id = R.color.white),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(16.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.background(
                                Color.White,
                                shape = RoundedCornerShape(10.dp)
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start
                        ) {
                            TextField(
                                value = mobileNumber,
                                onValueChange = {
                                    mobileNumber = it.take(15)
                                },
                                textStyle = TextStyle(fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)

                                ,
                                placeholder = {
                                    Text(
                                        stringResource(R.string.enter_mobile_number),
                                        textAlign = TextAlign.Start,
                                        color = colorResource(id = R.color.gray_9D9D9D),
                                        style = TextStyle(fontSize = 12.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular)))
                                    )
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors=TextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent
                                ),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                                leadingIcon = {
                                    Box {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            DialogCountryPicker(
                                                defaultCountryIdentifier = "kw",
                                                pickedCountry = { countryCode = it.countryCode },
                                                countryCodeTextColorAndIconColor = colorResource(id = R.color.black_161616),
                                                trailingIconComposable = {},
                                                isCircleShapeFlag = false,
                                                isCountryFlagVisible = false,
                                                isEnabled = false
                                            )
                                            VerticalDivider(
                                                modifier = Modifier
                                                    .width(1.dp)
                                                    .padding(vertical = 8.dp),
                                                color = colorResource(id = R.color.line_color)
                                            )
                                            Spacer(modifier = Modifier.padding(horizontal = 5.dp, vertical = 5.dp))
                                        }
                                    }
                                }
                            )
                        }

                        VerticalSpacer(value = 12)
                        VerticalSpacer(18)
                        Button(
                            onClick = {
                                if(validation(mobileNumber))
                                {
                                    myContext?.let { context ->
//                                        val request = ResetPassRequest(
//                                            countryCode = countryCode,
//                                            mobileNumber = mobileNumber)

                                        DeleteOTPScreen.COUNTRY_CODE = countryCode
                                        DeleteOTPScreen.PHONE_NUMBER = mobileNumber

                                        val token  = SharedPreference.get(this@DeleteAccount).accessToken
                                        val existMobileNumber=SharedPreference.get(this@DeleteAccount).mobileNumber
                                        if(mobileNumber==existMobileNumber) {
                                            if (NetworkUtil.isConnectionAvailable(context)) {
                                                val request = UserRequest(
                                                    countryCode,
                                                    mobileNumber = mobileNumber,
                                                    0.0,
                                                    0.0,
                                                    2,
                                                    ""
                                                )
                                                viewModel.sendUserDetails(request)
                                                viewModel.progress.value = true
                                            }
                                        }else{
                                            showToast(getString(R.string.log_in_to_your_account_to_delete_it))
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(id = R.color.green)
                            ),
                            contentPadding = PaddingValues(10.dp)
                        ) {
                            Text(text = stringResource(R.string.get_otp), color = Color.White, modifier = Modifier.padding(vertical = 5.dp),
                                style = TextStyle(fontSize = 14.sp, fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                            )
                        }
                    }
                }
            }
        }
    }

    fun validation(mobile:String): Boolean {
        if (mobile.isEmpty())
        {
            showToast("Please enter Mobile Number")
            return false
        } else if (mobile.length <7)
        {
            showToast(" Mobile Number should be of minimum 7 digits long")
            return false
        }
        return true

    }

    @Composable
    fun VerticalSpacer(value: Int) {
        Spacer(modifier = Modifier.height(value.dp))
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    @Preview(showBackground = true)
    @Composable
    fun ResetScreenPreview() {
        ResetScreenContent()
    }

    override fun onBackPressed() {
        super.onBackPressed()
//        startActivity(Intent(this,LoginScreen::class.java))
    }
}
