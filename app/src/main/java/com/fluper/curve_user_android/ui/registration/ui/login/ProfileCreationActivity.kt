package com.fluper.curve_user_android.ui.registration.ui.login

import android.Manifest
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import android.widget.DatePicker
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.MutableLiveData
import coil.compose.AsyncImage
import com.abi.simplecountrypicker.DialogCountryPicker
import com.canhub.cropper.CropImageContract
import com.canhub.cropper.CropImageView
import com.canhub.cropper.options
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.UserProfileRequest
import com.fluper.curve_user_android.request.UserProfileResponse
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.fluper.curve_user_android.request.saveUserToPreferences
import com.fluper.curve_user_android.ui.dialog.CommonUtils.isInputValid
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.checkPermissions
import com.fluper.curve_user_android.util.convertFormFileToMultipartBody
import com.fluper.curve_user_android.util.getImageUri
import com.fluper.curve_user_android.util.getPath
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.util.showToastLong
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.util.Calendar
import java.util.Date

class ProfileCreationActivity : ComponentActivity() {
    private var imgType = 0
    private val viewModel: M1ViewModel by viewModels()
    private var response: UserProfileResponse? = null

    //private var response:ResponseGetCoachProfile.Data?=null
    private var selectedTimeStamp = 0L

    private var imagePic = MutableLiveData<String>()

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setWHiteStatusBar()
        setContent {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.setSystemBarsAppearance(
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                    WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                )
            } else {
                @Suppress("DEPRECATION") window.decorView.systemUiVisibility =
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }

            // Optional: Change the status bar color
            window.statusBarColor = ContextCompat.getColor(this, R.color.hhhh)

            // greenStatusBarApp(activity = this, color = Color(0XFFF7F7F7))
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                UserProfileScreen()
            }
        }
        observer()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun observer() {
        viewModel.userProfileResponse.observe(this) { response ->

            val data = response?.data ?: return@observe

            // ---------- SAFE GENDER ----------
            val genderType = when (data.gender) {
                1 -> "Male"
                2 -> "Female"
                else -> "Other"
            }

            // ---------- SAFE DOB ----------
            val dob = data.dob ?: ""

            // ---------- SAFE HEIGHT & WEIGHT ----------
            val height = data.height?.toString().orEmpty()
            val weight = data.weight?.toString().orEmpty()

            // ---------- SAFE MOBILE ----------
            val mobile = data.mobileNumber?.toString().orEmpty()
            val countryCode = data.countryCode

            // ---------- CREATE USER MODEL ----------
            val dataProfile = UserProfileSaveModel(
                profileImage = data.profileImage,
                countryCode = countryCode,
                mobileNumber = mobile,
                fullName = data.fullName,
                gender = data.gender,
                genderType = genderType,
                dob = dob,
                height = height,
                weight = weight
            )

            // ---------- SAVE FULL PROFILE ----------
            saveUserToPreferences(this, dataProfile)

            // ---------- LIGHT-WEIGHT PREF DATA ----------
            SharedPreference.get(this).apply {
                userExist = true
                isLogin = true
                userID = data._id.orEmpty()
                mobileNumber = mobile
                fullName = data.fullName.orEmpty()
            }

            // ---------- DEBUG LOG ----------
            Log.d("TAG", "UserProfile Saved => $dataProfile")
            Log.d("TAG", "API Response => $data")

            // ---------- NAVIGATE ----------
            startActivity(Intent(this, BottomNavigationActivity::class.java))
            finish()
        }

        viewModel.progress.observe(this) {
            if (it) {
                CustomLoader.showLoader(this)
            } else {
                CustomLoader.hideLoader()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @RequiresApi(Build.VERSION_CODES.O)
    @Preview
    @Composable
    fun UserProfileScreen() {
        val context = LocalContext.current
        var fullName by remember { mutableStateOf(SharedPreference.get(context).fullName) }
        var mobileNumber by remember { mutableStateOf(SharedPreference.get(context).mobileNumber) }
        var countryCode by remember { mutableStateOf("+965") }
        var profileP by remember { mutableStateOf("") }
        var dob by remember { mutableStateOf("Enter DOB") }
        var height by remember { mutableStateOf("") }
        var weight by remember { mutableStateOf("") }
        var selectedGender by remember { mutableStateOf(0) }

        // ProfileImageAndEditButton()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .background(Color(0xFFFFFFFF)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CommonBackButtonCompleteProfile(
                title = "Complete your Profile",
                this@ProfileCreationActivity,
                R.drawable.back_btn,
                R.font.montserrat_semibold,
                R.color.text_black
            )

            profileP = ProfileImageAndEditButton()
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .background(Color(0xFFFFFFFF)), // Background color of the screen
                contentAlignment = Alignment.Center
            ) {
                Spacer(Modifier.height(15.dp))
                Column(
                    modifier = Modifier
                        .padding(6.dp)  // This adds padding around the Column
                        .background(
                            Color(0xFFF0F0F0), RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()) // Padding inside the Column
                        .fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    //ProfileImage()
                    Spacer(Modifier.height(8.dp))
                    CommonProfileTextField(
                        Font(R.font.montserrat_regular),
                        keyboardType = KeyboardType.Text,
                        label = "Enter Full Name",
                        value = fullName
                    ) { name ->
                        fullName = name
                    }

                    Spacer(Modifier.height(8.dp))
                    if (SharedPreference.get(context).isSocialLogin) {
                        Row(
                            modifier = Modifier.background(
                                Color.White, shape = RoundedCornerShape(10.dp)
                            ),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start
                        ) {
                            TextField(
                                value = mobileNumber,
                                onValueChange = { newNumber -> mobileNumber = newNumber },
                                textStyle = TextStyle(
                                    fontSize = 12.sp,
                                    color = Color(0XFF9D9D9D),
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),


                                placeholder = {
                                    Text(
                                        "Enter Mobile Number",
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
                                    imeAction = ImeAction.Next
                                ),
                                leadingIcon = {
                                    Box {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            DialogCountryPicker(
                                                defaultCountryIdentifier = "kw",
                                                pickedCountry = { countryCode = it.countryCode },
                                                countryCodeTextColorAndIconColor = colorResource(id = R.color.gray_9D9D9D),
                                                trailingIconComposable = {},
                                                isCircleShapeFlag = false,
                                                isCountryFlagVisible = false,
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
                                })
                        }
                        Spacer(Modifier.height(8.dp))
                    }

                    var showGender by remember { mutableStateOf(false) }
                    var gender by remember { mutableStateOf("Select Gender") }
                    var genderList = listOf("Male", "Female", "Other")
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }) {
                                showGender = !showGender

                            }) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                if (gender.contains("Select Gender")) {
                                    Text(
                                        text = gender,
                                        color = Color(0XFF9D9D9D),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(
                                            vertical = 18.dp, horizontal = 10.dp
                                        )
                                    )
                                } else {
                                    Text(
                                        text = gender,
                                        color = Color(0XFF333333),
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(
                                            vertical = 18.dp, horizontal = 10.dp
                                        )
                                    )
                                }

                                Image(
                                    painter = painterResource(id = R.drawable.down_arrow),
                                    contentDescription = "",
                                    modifier = Modifier
                                        .size(20.dp)
                                        .align(
                                            Alignment.CenterEnd
                                        )
                                        .padding(end = 10.dp)
                                )
                            }

                            AnimatedVisibility(visible = showGender) {

                                LazyColumn(modifier = Modifier.height(100.dp)) {

                                    items(genderList.size) {
                                        Text(
                                            text = genderList[it],
                                            color = Color.Black,
                                            fontSize = 14.sp,

                                            fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 16.dp, vertical = 5.dp)
                                                .clickable {
                                                    gender = genderList[it]
                                                    selectedGender = it + 1
                                                    showGender = false

                                                })
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {

                                val mYear: Int
                                val mMonth: Int
                                val mDay: Int

                                // Initializing a Calendar
                                val mCalendar = Calendar.getInstance()


                                // Fetching current year, month and day
                                mYear = mCalendar.get(Calendar.YEAR)
                                mMonth = mCalendar.get(Calendar.MONTH)
                                mDay = mCalendar.get(Calendar.DAY_OF_MONTH)

                                mCalendar.time = Date()

                                val mDatePickerDialog = DatePickerDialog(
                                    this@ProfileCreationActivity,
                                    { _: DatePicker, mYear: Int, mMonth: Int, mDayOfMonth: Int ->
                                        var day = ""
                                        if (mDayOfMonth.toString().length < 2) {
                                            day = "0${mDayOfMonth}"
                                        } else {
                                            day = mDayOfMonth.toString()
                                        }
                                        if (mMonth.toString().length < 2) {
                                            dob = "$day/0${mMonth + 1}/$mYear"
                                        } else {
                                            dob = "$day/${mMonth + 1}/$mYear"
                                        }
                                        mCalendar.set(mYear, mMonth, mDayOfMonth)
                                        selectedTimeStamp = mCalendar.timeInMillis
                                    },
                                    mYear,
                                    mMonth,
                                    mDay

                                )
                                var mx = Calendar.getInstance()
                                mx.add(Calendar.YEAR, -18)
                                mDatePickerDialog.datePicker.maxDate = System.currentTimeMillis()

                                mDatePickerDialog.show()

                            }
                            .background(Color.White, shape = RoundedCornerShape(10.dp)),
                    ) {
                        Text(
                            text = dob,
                            Modifier.padding(vertical = 18.dp, horizontal = 10.dp),
                            fontSize = 12.sp,
                            color = if (dob.toString()
                                    .contains("Enter DOB", true)
                            ) Color(0XFF9D9D9D) else Color(0XFF333333),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular))
                        )
                        Image(
                            painter = painterResource(id = R.drawable.calendar),
                            contentDescription = "",
                            modifier = Modifier
                                .align(
                                    Alignment.CenterEnd
                                )

                                .padding(end = 10.dp),
                            contentScale = ContentScale.FillBounds
                        )

                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    CommonTextView("Height (in cm)", Font(R.font.montserrat_semibold))

                    Spacer(Modifier.height(5.dp))
                    CommonProfileTextField(
                        font = Font(R.font.montserrat_regular),
                        keyboardType = KeyboardType.Number,
                        label = "Enter Height",
                        value = height               // 👈 required
                    ) { hgt ->
                        height = hgt
                    }

                    CommonTextView("Weight (in kg)", Font(R.font.montserrat_semibold))
                    CommonProfileTextFieldWeight(
                        Font(R.font.montserrat_regular),
                        keyboardType = KeyboardType.Number,
                        "Enter Weight"
                    ) { wg ->
                        weight = wg
                    }
                    Spacer(Modifier.height(24.dp))/*Button(
                        onClick = {
                            if (validation(fullName ,selectedTimeStamp,height,weight,profileP,gender))
                                viewModel.uploadUserProfile(UserProfileRequest(fullName,height,weight, profileImage =profileP,selectedTimeStamp.toString() ,selectedGender),
                                    SharedPreference.get(this@ProfileCreationActivity).accessToken)

                            viewModel.progress.value = true
                            //  startActivity(context, ProfileCreation2Activity::class)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(70.dp)
                            .padding(vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF33BD8C)
                        ),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Text("Continue", fontSize = 14.sp, fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                    }*/


                    Button(
                        onClick = {
                            if (validation(
                                    fullName,
                                    selectedTimeStamp,
                                    height,
                                    weight,
                                    profileP,
                                    gender,
                                    mobileNumber
                                )
                            ) {
                                if (NetworkUtil.isConnectionAvailable(this@ProfileCreationActivity)) {
                                    viewModel.uploadUserProfile(
                                        UserProfileRequest(
                                            fullName = fullName,
                                            height = height,
                                            weight = weight,
                                            profileImage = profileP,
                                            dob = selectedTimeStamp.toString(),
                                            gender = selectedGender,
                                            mobileNumber = mobileNumber,
                                            countryCode = "+965",
                                        ),
                                        SharedPreference.get(this@ProfileCreationActivity).accessToken
                                    )
                                    viewModel.progress.value = true
                                }

                            }
                            //  startActivity(context, ProfileCreation2Activity::class)
                        },
                        shape = CircleShape,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))
                    ) {
                        Text(
                            text = "Save",
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 14.sp,
                            color = Color.White,
                            modifier = Modifier.padding(start = 5.dp, top = 10.dp, bottom = 10.dp)
                        )
                    }
                }

            }
        }
    }


    @Composable
    fun showDatePicker(context: Context) {

        val year: Int
        val month: Int
        val day: Int

        val calendar = Calendar.getInstance()
        year = calendar.get(Calendar.YEAR)
        month = calendar.get(Calendar.MONTH)
        day = calendar.get(Calendar.DAY_OF_MONTH)
        calendar.time = Date()

        val date = remember { mutableStateOf("") }
        val datePickerDialog = DatePickerDialog(
            context, { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
                date.value = "$dayOfMonth/$month/$year"
            }, year, month, day
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(text = "Selected Date: ${date.value}")
            Spacer(modifier = Modifier.size(16.dp))
            Button(onClick = {
                datePickerDialog.show()
            }) {
                Text(text = "Open Date Picker")
            }
        }
    }


    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ProfileImageAndEditButton(): String {
        var showImagePicker by remember { mutableStateOf(false) }
        var showBottomSheet by remember { mutableStateOf(false) }
        val sheetState = rememberModalBottomSheetState()
        val scope = rememberCoroutineScope()
//        var profilePic by remember { mutableStateOf(if (response != null) response?.data?.profileImage else "") }

        val context = LocalContext.current
        var profilePic by remember {
            mutableStateOf(
                SharedPreference.get(context).senderImage1
                    ?: SharedPreference.get(context).senderImage ?: ""
            )
        }


        viewModel.uploadFileResponse.observe(this) {
            if (it.data != null) {
                profilePic = it.data.toString()
            }
        }

        Box(
            modifier = Modifier.padding(top = 16.dp), // Adjust this padding to align the FAB correctly with the box
        ) {
            AsyncImage(
                model = if (profilePic.isNullOrEmpty()) {
                    R.drawable.user_ic
                } else {
                    System.out.println(profilePic.toString())
                    profilePic
                },
                modifier = Modifier
                    .size(94.dp)
                    .clip(CircleShape)
                    .clickable {
                        if (checkPermissions()) {
                            showBottomSheet = true
                        } else {
                            requestPermissions()
                        }
                    }
                    .background(shape = CircleShape, color = Color.Transparent),
                contentScale = ContentScale.Crop,
                contentDescription = "uploadImage",
                placeholder = painterResource(id = R.drawable.user_ic),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(top = 20.dp)
            ) {

                Column(modifier = Modifier.padding(top = 25.dp)) {

                    Image(
                        painter = painterResource(id = R.drawable.add_new_address), // Replace 'example_image' with your image's file name
                        contentDescription = "add icon", modifier = Modifier
                            .padding(top = 30.dp)


                            .clip(CircleShape)
                    )
                }
                //  Icon(Icons.Default.Add, "Edit Profile")

            }
        }
        // Conditionally display the ImagePickerExample based on state
        if (showImagePicker) {
            ImagePickerExample { showImagePicker = false }
        }
        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = {
                    showBottomSheet = false
                },
                sheetState = sheetState,
            ) {
                // Sheet content
                Box(
                    modifier = Modifier.background(
                        Color.White, shape = RoundedCornerShape(topStart = 19.dp, topEnd = 19.dp)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 50.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Upload Image",
                            fontSize = 20.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                            color = Color.Black,
                            modifier = Modifier.padding(top = 19.dp)
                        )
                        Text(
                            text = "Choose from below option",
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            color = Color.Black,
                            modifier = Modifier.padding(top = 12.dp)
                        )

                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(top = 8.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.camera),
                                    contentDescription = "Camera",
                                    modifier = Modifier.clickable {

                                        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                                        resultLauncher.launch(cameraIntent)
                                        imgType = 2
                                        showBottomSheet = false
                                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                                            if (!sheetState.isVisible) {
                                                showBottomSheet = false
                                            }
                                        }
                                    })
                                Text(
                                    text = "Camera",
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    fontSize = 14.sp,
                                    color = Color.Black,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(top = 8.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.gallery),
                                    contentDescription = "Gallery",
                                    modifier = Modifier.clickable {
                                        val intent = Intent()
                                        intent.type = "image/*"
                                        intent.action = Intent.ACTION_GET_CONTENT
                                        Intent.createChooser(intent, "Select Picture")
                                        resultLauncher.launch(intent)
                                        imgType = 1
                                        showBottomSheet = false
                                        scope.launch { sheetState.hide() }.invokeOnCompletion {
                                            if (!sheetState.isVisible) {
                                                showBottomSheet = false
                                            }
                                        }


                                    })
                                Text(
                                    text = "Gallery",
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                    fontSize = 14.sp,
                                    color = Color.Black,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }

                        }

                    }

                }
            }
        }
        return profilePic.toString()

    }

    @Composable
    fun CustomHeader(title: String, onBackClicked: () -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFFF0F0F0))
                .padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClicked) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            Spacer(modifier = Modifier.width(56.dp))
            Text(
                text = title,
                color = Color.Black,
                fontSize = 18.sp,
                maxLines = 1,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis
            )
        }
    }


    @Composable
    fun ImagePickerExample(onDismiss: () -> Unit) {
        var imageUri by remember { mutableStateOf<Uri?>(null) }
        val context = LocalContext.current
        val pickImageLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            imageUri = uri
        }
        val takePictureLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicture()
        ) { success: Boolean ->
            if (success) {
                imageUri?.let { uri ->
                    // Update your UI here with the image URI
                }
            }
        }
        val cameraFileUri by remember {
            mutableStateOf(
                FileProvider.getUriForFile(
                    context,
                    context.packageName + ".provider",
                    File.createTempFile("image", ".jpg", context.cacheDir)
                )
            )
        }

        Column {
            Text("Open Gallery", modifier = Modifier.clickable {
                pickImageLauncher.launch("image/*")
            })

            Text("Open Camera", modifier = Modifier.clickable {
                imageUri = cameraFileUri
                takePictureLauncher.launch(cameraFileUri)
            })

            imageUri?.let {
                Image(
                    bitmap = it.toBitmap(context).asImageBitmap(),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }

    fun Uri.toBitmap(context: Context): Bitmap {
        return if (Build.VERSION.SDK_INT < 28) {
            MediaStore.Images.Media.getBitmap(context.contentResolver, this)
        } else {
            val source = ImageDecoder.createSource(context.contentResolver, this)
            ImageDecoder.decodeBitmap(source)
        }
    }


    /////////////image uploading/////////
    private fun requestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this, arrayOf(
                    Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES
                ), 111
            )
        } else {
            ActivityCompat.requestPermissions(
                this, arrayOf(
                    Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE
                ), 111
            )
        }
    }

    var resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (imgType == 1) {
                if (result.data?.data != null) {
                    val imageUri: Uri? = result?.data?.data
                    val bitmap: Bitmap = MediaStore.Images.Media.getBitmap(
                        this.contentResolver, Uri.parse(
                            imageUri.toString()
                        )
                    )
                    cropImage.launch(
                        options(uri = imageUri) {
                            setGuidelines(CropImageView.Guidelines.ON)
                            setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                        })
                }
            } else {
                if (result.data != null) {
                    val photo = result.data?.extras?.get("data") as Bitmap?

                    getPath(photo?.let { getImageUri(it) })?.let { File(it) }?.let {
                        /*  model.httpUploadProfile(
                              convertFormFileToMultipartBody(
                                  "uploadFile", it
                              )
                          )*/
                    }
                    var imgUri = photo?.let { getImageUri(it) }
                    cropImage.launch(
                        options(uri = imgUri) {
                            setGuidelines(CropImageView.Guidelines.ON)
                            setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                        })

                }
            }
        }


    private val cropImage = registerForActivityResult(CropImageContract()) { result ->
        if (result.isSuccessful) {
            // Use the returned uri.
            val uriContent = result.uriContent
            val uriFilePath = result.getUriFilePath(this)
            if (NetworkUtil.isConnectionAvailable(this)) {
                viewModel.uploadFile(
                    convertFormFileToMultipartBody(
                        "upload_user_file", File(uriFilePath.toString())
                    )
                )
            }
        } else {

            val exception = result.error
        }
    }

    private fun validation(
        fullname: String,
        dob: Long,
        height: String,
        weight: String,
        profileImg: String,
        gender: String,
        mobileNumber: String
    ): Boolean {/*   if (profileImg.isNullOrEmpty()){
               showToast("Please Upload your Image")
               return false
           }*/


        when {
            fullname.trim().isNullOrEmpty() -> {
                showToast("Please enter full Name")
                return false
            }

            mobileNumber.trim().isNullOrEmpty() -> {
                showToast("Please enter Mobile Number")
                return false
            }

            mobileNumber.trim().length < 7 -> {
                showToastLong("Mobile Number should be of minimum 7 digits long")
                return false
            }

            gender.trim().isNullOrEmpty() || gender.trim().equals("Select Gender") -> {
                showToast("Please select Gender")
                return false
            }

            dob == 0L -> {
                showToast("Please select DOB")
                return false
            }

            height.trim().isNullOrEmpty() -> {
                showToast("Please enter Height")
                return false
            }

            !isInputValid(height) -> {
                showToast("Please enter valid Height")
                return false
            }

            weight.trim().isNullOrEmpty() -> {
                showToast("Please enter Weight")
                return false
            }

            !isInputValid(weight) -> {
                showToast("Please enter valid Weight")
                return false
            }

            else -> {
                return true
            }
        }
    }
}




