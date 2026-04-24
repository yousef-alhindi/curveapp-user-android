package com.fluper.curve_user_android.ui.registration.ui.login

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import com.abi.simplecountrypicker.DialogCountryPicker
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.SocialSignUpRequest
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.fluper.curve_user_android.request.saveUserToPreferences
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.fluper.curve_user_android.ui.home.response.loginModel.UserRequest
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.setWHiteStatusBar
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.util.showToastLong
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class NumberLoginActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var pressedTime: Long = 0

    //private val viewModel: M1ViewModel by viewModels()
    // private lateinit var viewModel: M1ViewModel
    private val viewModel: M1ViewModel by viewModels()

    companion object {
        var moveToRes = false
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setWHiteStatusBar()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                LoginNumberUi()

            }
        }

        observer()
    }

    private fun observer() {
        viewModel.mResponseSignup.observe(this)
        {
            startActivity(Intent(this, OtpVerificationActivity::class.java))
            SharedPreference.get(this).accessToken = it.data.accessToken.toString()
        }
        viewModel.mError.observe(this) { showToast(it) }

        viewModel.progress.observe(this) {
            if (it) {
                CustomLoader.showLoader(this)
            } else {
                CustomLoader.hideLoader()
            }
        }



        viewModel.socialSignupResponse.observe(this) { socialResponse ->

            // Show message
//            showToast(socialResponse.message.toString())

            if (socialResponse.data?.user != null) {

                val user = socialResponse.data.user


                // Save access token
                SharedPreference.get(this).accessToken = socialResponse.data.accessToken.toString()
                SharedPreference.get(this).isLogin = true
                SharedPreference.get(this).isSocialLogin = true
                SharedPreference.get(this).fullName = user.fullName.toString()
                SharedPreference.get(this).senderImage1 = user.profileImage.toString()


                // Save userID
                SharedPreference.get(this).userID = user.id.toString()

                // Save profile image if available
                if (!user.profileImage.isNullOrEmpty()) {
                    SharedPreference.get(this).senderImage = user.profileImage.toString()
                }

                // Save gender type
                val genderType = when (user.gender) {
                    1 -> "Male"
                    2 -> "Female"
                    else -> "Other"
                }

                // DOB
                val dob = user.dob ?: ""

                // Create User model
                val userProfile = UserProfileSaveModel(
                    user.profileImage,
                    user.countryCode,
                    user.mobileNumber,
                    user.fullName,
                    user.gender,
                    genderType,
                    dob,
                    user.height.toString(),
                    user.weight.toString()
                )

                // Save user object
                saveUserToPreferences(this, userProfile)

                // Save mobile
                SharedPreference.get(this).mobileNumber = user.mobileNumber.toString()
                SharedPreference.get(this).fullName = user.fullName.toString()

                Log.d("TAG", "User Data: $userProfile")

                // Check profile completed or not
                if (user.isProfileCompleted != true) {
                    startActivity(Intent(this, ProfileCreationActivity::class.java))
                    finish()
                    return@observe
                }

                // After completed profile go to home
                if (NumberLoginActivity.moveToRes) {
                    NumberLoginActivity.moveToRes = false
                    SharedPreference.get(this).isLogin = true
                    startActivity(
                        Intent(this, OrderFoodActivity::class.java).putExtra("hit", "hit")
                    )
                } else {
                    startActivity(Intent(this, BottomNavigationActivity::class.java))
                }

                finish()

            } else {
                // API returned error
                showToast("Something went wrong!")
            }
        }

    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Preview
    @Composable
    fun LoginNumberUi() {
        val context = LocalContext.current
        val coroutineScope = rememberCoroutineScope()
        var countryCode by remember { mutableStateOf("") }
        var lat by remember { mutableStateOf(0.0) }
        var lng by remember { mutableStateOf(0.0) }
        var isChecked by remember { mutableStateOf(false) }
        val credentialManager = CredentialManager.create(context)

        Surface(
            color = Color.White,
            modifier = Modifier.fillMaxSize()
        ) {

            var number by remember { mutableStateOf(value = "") }
            val scrollState = rememberScrollState()
            requestLocationUpdates() {
                lat = it.latitude
                lng = it.longitude
            }

            Column(
                modifier = Modifier
                    .verticalScroll(scrollState)
                    .fillMaxSize(),

                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Image centered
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
                            .padding(0.dp, 30.dp, 0.dp, 0.dp)
                    )
                    Box(
                        modifier = Modifier
                            .align(
                                Alignment.CenterEnd
                            )
                            .padding(bottom = 70.dp)
                            .background(
                                color = Color(0XFFDAF3EB),
                                shape = RoundedCornerShape(topStart = 25.dp, bottomStart = 25.dp)
                            )
                    )
                    {

                        Text(
                            text = "Skip",
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                            color = Color.Black,
                            modifier = Modifier
                                .clickable {
                                    SharedPreference.get(this@NumberLoginActivity).userExist = false
                                    startActivity(
                                        Intent(
                                            this@NumberLoginActivity,
                                            BottomNavigationActivity::class.java
                                        )
                                    )
                                    finish()
                                }
                                .padding(vertical = 10.dp, horizontal = 24.dp))
                    }
                }

                // Two text views in left corner vertically
                Column(Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp)) {
                    Text(
                        stringResource(R.string.login_signup), style = TextStyle(
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            fontSize = 18.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.lorem_ipsum_dolor_sit_amet_consectetur_adipiscing),
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = Color(android.graphics.Color.parseColor("#9D9D9D")),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                        )
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .padding(16.dp)
                        .background(
                            color = Color(android.graphics.Color.parseColor("#F6F6F6")),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),

                        ) {
                        val cornerRadius = 16.dp
                        /* Row(
                             modifier = Modifier
                                 .background(Color.White, shape = RoundedCornerShape(4.dp))
                                 .padding(vertical = 4.dp),
                             verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start
                         ) {
                             TextField(
                                 value = number,
                                 onValueChange = { newNumber ->
                                     if (newNumber.length<15){
                                     number = newNumber} }, // Ensure this lambda updates the number state
                                 modifier = Modifier
                                     .fillMaxWidth()
                                     .height(50.dp)
                                     .padding(start = 15.dp), // Adjust width as needed, for example, 80% of the width
                                 placeholder = { Text("Enter Mobile Number", color = Color.Gray) }, // Correctly set the placeholder
                                 shape =  RoundedCornerShape(cornerRadius), // Ensure shape is appropriate; CircleShape might not be suitable for a TextField
                                 colors = TextFieldDefaults.textFieldColors(
                                     containerColor = Color.White,
                                     focusedIndicatorColor = Color.Transparent,
                                     unfocusedIndicatorColor = Color.Transparent
                                 ),
                                 singleLine = true, // Add this if you want the TextField to be single-line
                                 keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)// Adjust keyboard options as needed
                                 , leadingIcon = {
                                     Box {
                                         Row(verticalAlignment = Alignment.CenterVertically) {
                                             DialogCountryPicker(
                                                 defaultCountryIdentifier = "kw",
                                                 pickedCountry = {
                                                     countryCode = it.countryCode
                                                     Log.d("PickedCountry", it.toString())
                                                 }, countryCodeTextColorAndIconColor = Color(0XFF161616),
                                                 trailingIconComposable = {
                                                 },


                                                 isCircleShapeFlag = false, isCountryFlagVisible = false
                                             )
                                             VerticalDivider(
                                                 modifier = Modifier
                                                     .width(1.dp),
                                                 color = Color(0XFFDAF3EB)
                                             )


                                         }
                                     }

                                 })}
 */
                        Row(
                            modifier = Modifier.background(
                                Color.White, shape = RoundedCornerShape(10.dp)
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start
                        ) {
                            TextField(
                                value = number,
                                onValueChange = { newNumber ->
                                    if (newNumber.length < 15) {
                                        number = newNumber
                                    }
                                }, // Ensure this lambda updates the number state
                                textStyle = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.enter_mobile_number),
                                        color = colorResource(id = R.color.gray_9D9D9D),
                                        fontSize = 12.sp,
                                        textAlign = TextAlign.Start,
                                        style = TextStyle(
                                            fontSize = 12.sp,
                                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                                        ),
                                    )

                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    disabledContainerColor = Color.White,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent
                                ),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done
                                ),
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
                                            Spacer(
                                                modifier = Modifier.padding(
                                                    horizontal = 5.dp,
                                                    vertical = 5.dp
                                                )
                                            )

                                        }
                                    }
                                }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically,

                            ) {
                            // initial state set to true

                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = {
                                    isChecked = it
                                }, colors = CheckboxDefaults.colors(
                                    checkedColor = Color(0xFF33BD8C),    // Color when checked
                                    uncheckedColor = Color(0XFFDBDBDB),         // Color when not checked
                                    checkmarkColor = Color.White         // Color of the checkmark
                                )
                            )
                            Text(
                                stringResource(R.string.accept_terms_conditions),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp,
                                color = Color(0XFF848484)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                if (validation(number, isChecked)) {
                                    if (NetworkUtil.isConnectionAvailable(this@NumberLoginActivity)) {
                                        val request =
                                            UserRequest(
                                                countryCode,
                                                number,
                                                lat,
                                                lng,
                                                2,
                                                SharedPreference.get(this@NumberLoginActivity).deviceToken
                                            )
                                        viewModel.sendUserDetails(request)
                                        viewModel.progress.value = true
                                    }

                                }
                            }, modifier = Modifier.fillMaxWidth(),

                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0XFF33BD8C)
                                //buttonColor= buttonColor.green,
                                //contentColor = textColor
                            ),

                            contentPadding = PaddingValues(10.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.continue_),
                                color = Color.White,
                                modifier = Modifier.padding(vertical = 5.dp),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                            )
                        }
                    }
                }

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
                        text = "Or",
                        modifier = Modifier.padding(horizontal = 8.dp),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black),
                        fontFamily = FontFamily(Font(R.font.montserrat_regular))
                    )
                    Divider(
                        modifier = Modifier.weight(1f),
                        color = colorResource(id = R.color.grayish),
                        thickness = 1.dp
                    )
                }

                // Three full width buttons with image and text
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 50.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0XFFEA4335)
                            //buttonColor= buttonColor.green,
                            //contentColor = textColor
                        ),
                        contentPadding = PaddingValues(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable {
                                LoginWithGoogle(
                                    activity = this@NumberLoginActivity,
                                    credentialManager = credentialManager,
                                    coroutineScope = coroutineScope
                                )
                            }
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.google_small),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                alignment = Alignment.Center,
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.continue_with_google),
                                modifier = Modifier.padding(vertical = 5.dp),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                            )
                        }
                    }

                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0XFF4285F4)
                            //buttonColor= buttonColor.green,
                            //contentColor = textColor
                        ),
                        contentPadding = PaddingValues(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.facebook_small),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                alignment = Alignment.Center,
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.continue_with_facebook),
                                modifier = Modifier.padding(vertical = 5.dp),
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                            )
                        }
                    }


//                    for continue with apple
//                    Button(
//                        onClick = { },
//                        modifier = Modifier.fillMaxWidth(),
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = Color(0XFF000000)
//                            //buttonColor= buttonColor.green,
//                            //contentColor = textColor
//                        ),
//
//                        ) {
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically
//                        ) {
//                            Image(
//                                painter = painterResource(id = R.drawable.apple_small),
//                                contentDescription = null,
//                                modifier = Modifier.size(24.dp),
//                                alignment = Alignment.Center,
//                                contentScale = ContentScale.Crop
//                            )
//                            Spacer(modifier = Modifier.width(8.dp))
//                            Text(
//                                text = "Continue with Apple",
//                                modifier = Modifier.padding(vertical = 5.dp),
//                                fontSize = 14.sp,
//                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
//                            )
//                        }
//                    }

                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }

    private fun validation(mobileNumber: String, checc: Boolean): Boolean {
        if (mobileNumber.trim().isNullOrEmpty()) {
            showToast("Please enter Mobile Number")
            return false
        } else if (mobileNumber.trim().length < 7) {
            showToastLong("Mobile Number should be of minimum 7 digits long")
            return false
        } else if (!checc) {
            showToast("Please accept Terms & Conditions")
            return false
        } else {
            return true
        }


    }

    @Composable
    fun RoundedButton(
        onClick: () -> Unit,
        buttonText: String,
        @SuppressLint("ResourceAsColor")
        buttonColor: Color = Color(R.color.green),
        textColor: Color = Color.White,
        shape: Shape = RoundedCornerShape(16.dp)
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            shape = shape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF33BD8C),
                //buttonColor= buttonColor.green,
                contentColor = textColor
            )

        ) {
            Text(
                text = buttonText,
                color = textColor,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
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

                /* if (googleCred.phoneNumber.isNullOrEmpty()) {
                     showDialogForMobileNubileNo()
                 } else {
                     //hit api for otp verification


                 }*/

                viewModel.socialSignup(
                    request = SocialSignUpRequest(
                        fullName = googleCred.displayName.toString(),
                        socialType = 1,
                        uniqueId = idToken,
                        profileImage = googleCred.profilePictureUri.toString(),
                        deviceType = 1,
                        deviceToken = SharedPreference.get(context).deviceToken
                    )
                )


            } catch (e: GoogleIdTokenParsingException) {
                Log.e("GoogleLogin", "Invalid ID Token", e)
            }
        } else {
            Log.e("GoogleLogin", "Unexpected Credential Type")
        }
    }


    @Composable
    fun requestLocationUpdates(onFetch: (LatLng) -> Unit) {
        val fusedLocationClient: FusedLocationProviderClient =
            LocationServices.getFusedLocationProviderClient(LocalContext.current)
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ),
                111
            )
        }
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                onFetch(
                    LatLng(
                        location?.latitude ?: 0.0,
                        location?.longitude ?: 0.0
                    )
                )

                // Got last known location. In some rare situations this can be null.
                // You can use location here
            }

        // Set up location updates
        // Use fusedLocationClient.requestLocationUpdates() to continuously get location updates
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

    /*
        fun showDialogForMobileNubileNo(context: Context, viewModel: M1ViewModel) {
            val dialog = android.app.AlertDialog.Builder(context).create()
            val v = LayoutInflater.from(context).inflate(R.layout.logout_popup, null)

            dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
            dialog.apply {
                setView(v)
                setCancelable(false)
                val btnCancel = v.findViewById<AppCompatButton>(R.id.cancel)
                val btnAccept = v.findViewById<AppCompatButton>(R.id.accept)

                btnCancel.setOnClickListener {
                    dialog.dismiss()
                }

                btnAccept.setOnClickListener {
                    val activityContext = context as? Activity
                    activityContext?.let {
                        viewModel.logoutResponse(SharedPreference.get(context).accessToken)
                        SharedPreference.get(context).accessToken = ""
                        SharedPreference.get(context).isLogin = false
                        SharedPreference.get(context).userID = ""
                        SharedPreference.get(context).addressID = ""
                        SharedPreference.get(context).addressDetails = ""
                        SharedPreference.get(context).addresslabel = ""
                        SharedPreference.get(context).deliveryAmount = 0
                        SharedPreference.get(context).deliveryAmountPackage = 0
                        SharedPreference.get(context).addressDetailsMigrate = ""
                        SharedPreference.get(context).addresslabelMigrate = ""
                        SharedPreference.get(context).addressIDMigrate = ""
                        SharedPreference.get(context).homeAddressCoordinates = emptyList()
                        SharedPreference.get(context).restaurantAddressCoordinates = emptyList()
                        saveUserToPreferences(context, null)
                        it.startActivity(Intent(it, NumberLoginActivity::class.java))
                        it.finish()
                    }
                }
            }.show()
        }*/

}