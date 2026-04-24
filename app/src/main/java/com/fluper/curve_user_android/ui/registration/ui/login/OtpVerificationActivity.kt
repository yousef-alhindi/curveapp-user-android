package com.fluper.curve_user_android.ui.registration.ui.login

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.fluper.curve_user_android.request.saveUserToPreferences
import com.fluper.curve_user_android.ui.dialog.CommonUtils.isPackageInstalled
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.setWHiteStatusBar
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.delay

class OtpVerificationActivity : ComponentActivity() {

    private val viewModel: M1ViewModel by viewModels()
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setWHiteStatusBar()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                OtpVerificationUi()
            }

        }
        observer()
    }


    @RequiresApi(Build.VERSION_CODES.O)
    private fun observer() {
        viewModel.otpResponse.observe(this) { response ->
            // Handle the API response
            if (response.success) {
                SharedPreference.get(this).userID = response.data?._id.toString()
                SharedPreference.get(this).accessToken = response.data?.accessToken.toString()
                SharedPreference.get(this).userExist = true
                SharedPreference.get(this).isLogin = true

                if (!response?.data?.profileImage.isNullOrEmpty()) {
                    SharedPreference.get(this).senderImage = response?.data?.profileImage.toString()
                }
                // Show successful data
                if (response.data?.isProfileCompleted != true) {
                    startActivity(Intent(this, ProfileCreationActivity::class.java))
                    finish()
                } else {
                    SharedPreference.get(this).isLogin = true
                    val gender = response.data?.gender
                    var genderType = ""
                    if (gender == 1) {
                        genderType = "Male"
                    } else if (gender == 2) {
                        genderType = "Female"
                    } else {
                        genderType = "Other"
                    }
                    var dob = ""
                    if (response.data?.dob != null) {
                        dob = response.data?.dob.toString()
                    }

                    val user = UserProfileSaveModel(
                        response.data?.profileImage,
                        response.data?.countryCode,
                        response.data?.mobileNumber.toString(),
                        response.data?.fullName,
                        response.data?.gender,
                        genderType,
                        dob,
                        response.data?.height,
                        response.data?.weight)
                    // Save the User object to SharedPreferences
                    saveUserToPreferences(this, user)
                    //package
//                    val pm: PackageManager = getPackageManager()
//                    val isInstalled: Boolean = isPackageInstalled("com.fluper.curve_user_android", pm)

                    SharedPreference.get(this).mobileNumber = response.data?.mobileNumber.toString()
                    if (NumberLoginActivity.moveToRes) {
                        NumberLoginActivity.moveToRes = false
                        SharedPreference.get(this).isLogin = true
                        startActivity(
                            Intent(this, OrderFoodActivity::class.java).putExtra("hit", "hit"))

                    } else {
                        startActivity(Intent(this, BottomNavigationActivity::class.java))
                    }
                    finish()
                }


                println("observer otp : ${response.message}, Token: ${response.data?.accessToken}")
            } else {
                // Handle failure
                showToast(response.message)

            }
        }



        viewModel.resendotpResponse.observe(this, { response ->
            // Handle the API response
            if (response.success) {
                // Show successful data
                //  startActivity(Intent(this,LoginDetailActivity::class.java))
                // SharedPreference.get(this).accessToken = response.data?.accessToken.toString()
                Toast.makeText(
                    this@OtpVerificationActivity,
                    response.message + "",
                    Toast.LENGTH_SHORT
                ).show()
                println("observer otp : ${response.message}, Token: ${response.data?.accessToken}")
            } else {
                // Handle failure
                showToast(response.message)
                println("Failed: ${response.message}")
            }
        })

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
    @Preview
    @Composable
    fun OtpVerificationUi() {
        Surface(
            color = Color.White,
            modifier = Modifier.fillMaxSize()
        ) {
            var focous= LocalFocusManager.current
            var otpValues by remember { mutableStateOf(List(6) { "" }) }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.back_btn),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .clickable { onBackPressedDispatcher.onBackPressed() },
                    alignment = Alignment.TopStart
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        ,
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.splash_logo),
                        contentDescription = null,
                        modifier = Modifier
                            .size(150.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Your image
                    Text(
                        text = "OTP Verification",
                        fontSize = 18.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "6 digit OTP has been sent to your registered Mobile Number.",
                        modifier = Modifier.align(Alignment.Start),
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                        color = Color(0XFF9D9D9D)
                    )

                    var otpValues by remember { mutableStateOf(List(6) { "" }) }
                    var otpHint = listOf("", "", "", "", "", "")
                    var currentFocusedIndex by remember { mutableStateOf(0) }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val focusRequesters = remember {
                            Array(6) { FocusRequester() }
                        }

                        for (i in otpHint.indices) {
                            TextField(
                                value = otpValues[i],

                                onValueChange = { newValue ->
                                    if (newValue.length<1){
                                        if (i>0) {
                                            focusRequesters[i - 1].requestFocus()
                                        }
                                    }
                                    if (newValue.length < 2) {
                                        otpValues = otpValues.toMutableList().apply {
                                            if (newValue.toString().length < 6) {
                                                this[i] = newValue
                                            }
                                        }
                                        if (otpValues[i].toString().length == 1 && i < 5) {
                                            focusRequesters[i + 1].requestFocus()
                                        }
                                    }
                                },

                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Phone,
                                ),
                                shape = RoundedCornerShape(10.dp),
                                visualTransformation = OneDigitVisualTransformation(),
                                modifier = Modifier
                                    .weight(1f)
                                    .focusRequester(focusRequesters[i])
                                    .onFocusChanged { focusState ->
                                        if (focusState.isFocused) {
                                            currentFocusedIndex = i
                                        }
                                    },
                                textStyle = TextStyle(textAlign = TextAlign.Center, fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                singleLine = true,
                                placeholder = { Text(otpHint[i]) },
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color(0XFFF6F6F6),
                                    unfocusedContainerColor = Color(0XFFF6F6F6),
                                    focusedIndicatorColor = Color(0XFF33BD8C),
                                    unfocusedIndicatorColor = Color.Transparent,
                                    focusedLabelColor = Color.Black,
                                    disabledContainerColor = Color.White,
                                    cursorColor = Color(0XFF161616),
                                    disabledIndicatorColor = Color.Transparent
                                )
                            )
                        }
                    }

                    Row {
                        ClickableTextExample() {
                            if (it)
                            {
                                otpValues= listOf("","","","","","")
                                // otpValue= ""
                                focous.clearFocus(true)
                            }
                        }
                    }

//                    // Resend OTP text
//                    ClickableTextExample(){
//                        if (it){
//                            otpValues= listOf("","","","","","")
//                            focous.clearFocus(true)
//
//                        }
//                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = {

                            // val singleNumber: Int = otpValues.toString().toInt()
                            if (!otpValues.contains("")){

                            val cleanedInput =
                                otpValues.toString().removeSurrounding("[", "]").split(", ")
                                    .map { it.trim() }

                            try {
                                val numberString = cleanedInput.joinToString(separator = "")
                                val resultNumber = numberString.toInt()
                                println(resultNumber)

                                if(NetworkUtil.isConnectionAvailable(this@OtpVerificationActivity)) {
                                    viewModel.verifyOtp(SharedPreference.get(this@OtpVerificationActivity).accessToken,
                                        otpValues.joinToString(""))
                                    viewModel.progress.value = true
                                }

                            } catch (e: NumberFormatException) {
                                showToast("Please Enter OTP")
                                println("Error: Input contains non-integer values or could not be converted to an integer.")
                            } catch (e: Exception) {
                                println("An unexpected error occurred: ${e.message}")
                            }

                        }
                            else{
                                showToast("Please enter OTP")
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),

                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF33BD8C),
                        )
                    ) {
                        Text("Submit", fontSize = 14.sp, fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                    }
                }
            }
        }

    }

    private fun validation(mobileNumber: String): Boolean {
        if (mobileNumber.isNullOrEmpty()) {
            showToast("Please Enter Otp " + mobileNumber)
            return false
        } else {
            return true
        }
    }


    @Composable
    fun ClickableTextExample(onResent:(Boolean)->Unit) {
        Box(
            contentAlignment = Alignment.CenterStart, // This aligns the Text inside the Box
            modifier = Modifier.fillMaxWidth() // Ensures the Box takes full width if needed
        ) {
            var timeLeft by remember { mutableStateOf(30) }
            var startTimer by remember { mutableStateOf(true) }
            var resend by remember { mutableStateOf("")}
            var color by remember { mutableStateOf( Color(0XFF848484))}

            Text(
                text = resend,
                fontSize = 12.sp,
                color = color,
                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                modifier = Modifier.clickable {
                    if (resend.toString().contains("Resend")) {
                        startTimer = true
                        onResent(true)
                        viewModel.resendOtp(SharedPreference.get(this@OtpVerificationActivity).accessToken)

                    } else {
                        startTimer = false


                    } // Only clickable, no align needed here
                })


            val context = LocalContext.current
            if (startTimer) {
                LaunchedEffect(key1 = Unit) {
                    val countDownTimer = object : CountDownTimer(90000, 1000) {
                        override fun onTick(millisUntilFinished: Long) {
                            timeLeft = (millisUntilFinished / 1000).toInt()
                                color =Color(0XFF848484)
                            resend = "Resend OTP in $timeLeft seconds"

//                            if (timeLeft.toString().length<2){
//                                resend="00:0$timeLeft"
//                            }
//                            else {
//                                resend = "00:"+timeLeft.toString()
//                            }

                        }

                        override fun onFinish() {
                            timeLeft = 0
                            startTimer = false
                        }
                    }
                    countDownTimer.start()

                    // Delay for 1 second after countdown finishes to show 0
                    delay(1000)

                }
            } else {
                color= Color(0XFF33BD8C)
                resend = "Resend OTP"
            }
        }
    }
}
    class OneDigitVisualTransformation : VisualTransformation {
        override fun filter(text: AnnotatedString): TransformedText {
            val transformedText = if (text.text.length > 1) {
                text.text.subSequence(0, 1)
            } else {
                text.text
            }
            val offsetMapping = OneDigitOffsetMapping(transformedText.length)
            return TransformedText(AnnotatedString(transformedText.toString()), offsetMapping)
        }


    }

class OneDigitOffsetMapping(private val transformedLength: Int) : OffsetMapping {
    override fun originalToTransformed(offset: Int): Int {
        return if (offset <= transformedLength) offset else transformedLength
    }

    override fun transformedToOriginal(offset: Int): Int {
        return offset
    }
}
