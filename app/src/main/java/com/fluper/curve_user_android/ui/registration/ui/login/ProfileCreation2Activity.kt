package com.fluper.curve_user_android.ui.registration.ui.login

import android.Manifest
import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.widget.DatePicker
import android.widget.Toast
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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.app.ActivityCompat
import androidx.lifecycle.Observer
import coil.compose.AsyncImage
import coil.compose.rememberImagePainter
import com.abi.simplecountrypicker.DialogCountryPicker
import com.canhub.cropper.CropImageContract
import com.canhub.cropper.CropImageView
import com.canhub.cropper.options
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.base.MyApplication
import com.fluper.curve_user_android.databinding.LayoutCameraGallery1Binding
import com.fluper.curve_user_android.request.UserProfileRequest
import com.fluper.curve_user_android.request.UserProfileResponse
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.fluper.curve_user_android.request.getUserFromPreferences
import com.fluper.curve_user_android.request.saveUserToPreferences
import com.fluper.curve_user_android.ui.deleteaccount.DeleteAccount
import com.fluper.curve_user_android.ui.dialog.CommonUtils.formatTimestampToDateString
import com.fluper.curve_user_android.ui.home.orderfood.greenStatusBarApp
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.NetworkUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.checkPermissions
import com.fluper.curve_user_android.util.getImageUri
import com.fluper.curve_user_android.util.showProgress
import com.fluper.curve_user_android.util.showToast
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import com.google.accompanist.systemuicontroller.SystemUiController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.google.android.material.bottomsheet.BottomSheetDialog
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream
import java.util.Calendar

class ProfileCreation2Activity : ComponentActivity() {
    private val viewModel: M1ViewModel by viewModels()
    private var response: UserProfileResponse? = null
    var mImageType = 1
    private var selectedTimeStamp = 0L

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initView()
        setContent {
            greenStatusBarApp(activity = this, color = Color(0XFFF7F7F7))
            // Curve_User_androidTheme {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                UserProfileScreen()
            }
            // }
        }
        observer()
    }

    private fun initView() {
        val data = getUserFromPreferences(this)
        NumberLoginActivity.moveToRes = false
        viewModel.mProfileImgUrl.value = data?.profileImage.toString()
    }

    /*******************captur profile image************/

    private val cropImage = registerForActivityResult(CropImageContract()) { result ->
        if (result.isSuccessful) {
            val imageFile = result.uriContent?.let { uriToFile(this, it) }
            imageFile?.let {
                if (viewModel.checkInternetConnection()) {
                    val multipartBody = convertFileToMultipartBody("upload_user_file", imageFile)
                    viewModel.uploadFile(multipartBody)
                    viewModel.progress.value = true
                } else {
                    viewModel.progress.value = false
                    showToastC(
                        MyApplication.appContext,
                        "Please check your internet connection and try again"
                    )
                }
            }
        } else {
            // An error occurred.
            val exception = result.error
        }
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    @Composable
    fun CaptureProfilePhoto() {
        var showImg by remember { mutableStateOf(false) }
        if (showImg) {
            showImg = previewImage(imageUrl = viewModel.mProfileImgUrl.value.toString())
        }
        val context = LocalContext.current
        val galleryLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        )
        { uri ->

            uri?.let {
                cropImage.launch(
                    options(uri = uri) {
                        setGuidelines(CropImageView.Guidelines.ON)
                        setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                    }
                )
            }
        }

        val cameraLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val image = result.data?.extras?.get("data") as Bitmap?
                var imgUri = image?.let { getImageUri(it) }
                cropImage.launch(
                    options(uri = imgUri) {
                        setGuidelines(CropImageView.Guidelines.ON)
                        setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                    }
                )
            }
        }


        Box(modifier = Modifier.clickable {
            if (checkPermissions()) {
                openSheetCameraGallery1(
                    onCameraClick = {
                        cameraLauncher.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
                    },
                    onGalleryClick = { galleryLauncher.launch("image/*") },
                    onPdfClick = {}
                )

            } else {
                requestPermissions()
            }
        }) {
            when {
                viewModel.mProfileImgUrl.value != "" -> Image(
                    painter = rememberImagePainter(
                        request = coil.request.ImageRequest.Builder(LocalContext.current)
                            .data(viewModel.mProfileImgUrl.value).placeholder(R.drawable.user_ic)
                            .build()
                    ),

                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp)
                        .clickable {
                            if (checkPermissions()) {
                                mImageType = 1
                                openSheetCameraGallery1(
                                    onCameraClick = {
                                        cameraLauncher.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
                                    },
                                    onGalleryClick = { galleryLauncher.launch("image/*") },
                                    onPdfClick = {}
                                )

                            } else {
                                requestPermissions()
                            }
//                            if (!viewModel.mProfileImgUrl.value.isNullOrBlank()) showImg = true
                        }
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop)

                else -> Image(
                    painter = painterResource(id = R.drawable.user_ic),
                    contentDescription = null
                )
            }
        }
    }

    fun uriToFile(context: Context, uri: Uri): File? {
        val contentResolver = context.contentResolver ?: return null
        var time = System.currentTimeMillis()
        val tempFile = File(context.cacheDir, "img$time")
        contentResolver.openInputStream(uri)?.use { inputStream ->
            FileOutputStream(tempFile).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
        return tempFile
    }

    fun convertFileToMultipartBody(partName: String, file: File): MultipartBody.Part {
        val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData(partName, file.name, requestFile)
    }

    private fun requestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this, arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_MEDIA_IMAGES,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ), 111
            )
        } else {
            ActivityCompat.requestPermissions(
                this, arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ), 111
            )
        }
    }

    fun openSheetCameraGallery1(
        onCameraClick: () -> Unit,
        onGalleryClick: () -> Unit,
        onPdfClick: (() -> Unit)? = null
    ) {
        val dialog = BottomSheetDialog(this)
        val binding = LayoutCameraGallery1Binding.inflate(layoutInflater)
        dialog.setContentView(binding.root)
        dialog.show()
        binding.mCamera.setOnClickListener {
            onCameraClick()
            dialog.dismiss()
        }
        binding.mGallery.setOnClickListener {
            onGalleryClick()
            dialog.dismiss()
        }
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    @Composable
    fun previewImage(imageUrl: String): Boolean {
        // State to control visibility of the image dialog
        var showImageDialog by remember { mutableStateOf(true) }

        val systemUiController: SystemUiController = rememberSystemUiController()
        systemUiController.isStatusBarVisible = false
        systemUiController.setStatusBarColor(Color.Transparent)

        // Full-screen dialog with animation
        AnimatedVisibility(
            visible = showImageDialog,
            modifier = Modifier.background(color = Color.White)
        ) {
            Dialog(
                onDismissRequest = { showImageDialog = false }, // Allow dismissing the dialog
                properties = DialogProperties(
                    usePlatformDefaultWidth = false,
                )
            ) {
                // Full-screen card container
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Color.White), // Occupy entire screen
                    shape = RoundedCornerShape(0.dp), // No rounded corners
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    // Box to hold the image and toolbar
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White) // Background color
                    ) {
                        // Display the image
                        AsyncImage(
                            model = imageUrl,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                        // Custom toolbar with close button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(colorResource(id = R.color.white)) // Toolbar background with transparency
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Title text (if needed)
                            Text(
                                text = "",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                modifier = Modifier.padding(start = 8.dp)
                            )

                            // Close button
                            Image(
                                painter = painterResource(id = R.drawable.ic_close),
                                contentDescription = "",
                                alignment = Alignment.TopEnd,
                                modifier = Modifier
                                    .width(35.dp)
                                    .height(35.dp)
                                    .clickable {
                                        showImageDialog = false
                                    })
                        }
                    }
                }
            }
        }
        return showImageDialog
    }

    @Composable
    fun ProfileImageAndEditButton2() {
        Box(
            modifier = Modifier
                .size(120.dp)
                .padding(bottom = 16.dp), // Adjust this padding to align the FAB correctly with the box
            contentAlignment = Alignment.BottomCenter
        ) {
            Image(
                painter = painterResource(id = R.drawable.user_ic), // Replace 'example_image' with your image's file name
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            FloatingActionButton(
                onClick = {
                    // Action for the button click
                },
                modifier = Modifier
                    .size(16.dp)
                    .align(Alignment.BottomCenter)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.add_new_address), // Replace 'example_image' with your image's file name
                    contentDescription = "add icon",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                )
                //  Icon(Icons.Default.Add, "Edit Profile")
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            111 -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    // Permission granted
                    Toast.makeText(this, "Permission granted", Toast.LENGTH_SHORT).show()
                } else {
                    // Permission denied
                    Toast.makeText(
                        this,
                        "Please allow the camera permission from Phone Settings",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun observer() {
        viewModel.userProfileResponse.observe(this, Observer { response ->
            // Update your UI here based on the response
            println(response)
            if (response.success) {
                // Show successful data
                val gender = response.data?.gender
                var genderType = ""
                if (gender == 1) {
                    genderType = "Male"
                } else if (gender == 2) {
                    genderType = "Female"
                } else {
                    genderType = "Other"
                }
                val user = UserProfileSaveModel(
                    response.data?.profileImage,
                    response.data?.countryCode,
                    response.data?.mobileNumber.toString(),
                    response.data?.fullName,
                    response.data?.gender,
                    genderType,
                    response.data?.dob!!.toString() ?: "",
                    response.data?.height,
                    response.data?.weight
                )
                // Save the User object to SharedPreferences
                saveUserToPreferences(this, user)
                onBackPressedDispatcher.onBackPressed()
                //  SharedPreference.get(this).accessToken = response.data.accessToken.toString()
//                println("observer: ${response.message}, Token: ${response.data?.accessToken}")
            } else {
                // Handle failure
                println("Failed: ${response.message}")
            }
        })

        viewModel.uploadFileResponse.observe(this) { response ->
            if (response.success == true) {
                viewModel.progress.value = false
                when (mImageType) {
                    1 -> viewModel.mProfileImgUrl.value = response.data.toString()
                }
            } else {
                viewModel.progress.value = false
                println("Failed:")
            }
        }

        viewModel.progress2.observe(this) {
            if (it) {
                CustomLoader.showLoader(this)
            } else {
                CustomLoader.hideLoader()
            }
        }
    }

    /***********Validation***************/
    private fun validation(
        fullname: String,
        dob: String,
        height: String,
        weight: String,
        profileImg: String,
        gender: String
    ): Boolean {
        if (gender.trim().isNullOrEmpty()) {
            showToast("Please select your gender")
            return false
        } else if (fullname.trim().isNullOrEmpty()) {
            showToast("Please Enter Name")
            return false
        } else if (dob.trim().isNullOrEmpty()) {
            showToast("Please Enter DOB")
            return false
        } else if (height.trim().isNullOrEmpty()) {
            showToast("Please Enter Height")
            return false
        } else if (weight.trim().isNullOrEmpty()) {
            showToast("Please Enter Weight")
            return false
        } else {
            return true
        }
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    @OptIn(ExperimentalMaterial3Api::class)
    @Preview
    @Composable
    fun UserProfileScreen() {
        val context = LocalContext.current
        val retrieveData = getUserFromPreferences(context)


        var fullName by remember { mutableStateOf(retrieveData?.fullName ?: "") }
        var weight by remember { mutableStateOf(retrieveData?.weight ?: "") }
        var height by remember { mutableStateOf(retrieveData?.height ?: "") }

        var countryCode by remember { mutableStateOf("") }

//      val changedate = formatTimestampToDateString(retrieveData?.dob.toString().toLong())
        var enterDOB by remember { mutableStateOf(retrieveData?.dob.toString() ?: "Enter DOB") }
        val showPress by viewModel.progress.observeAsState()

        showProgress(showPress ?: false)

        //from sharedprefernces

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .background(Color(0xFFFFFFFF)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CommonBackButtonProfile(
                title = "My Profile",
                this@ProfileCreation2Activity,
                R.drawable.back_btn,
                R.font.montserrat_semibold,
                R.color.text_black
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                val cameraLauncher =
                    rememberLauncherForActivityResult(contract = ActivityResultContracts.StartActivityForResult()) { result ->
                        if (result.resultCode == Activity.RESULT_OK) {
                            val image = result.data?.extras?.get("data") as Bitmap?

                            var imgUri = image?.let { getImageUri(it) }
                            cropImage.launch(
                                options(uri = imgUri) {
                                    setGuidelines(CropImageView.Guidelines.ON)
                                    setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                                }
                            )
                        }
                    }

                val galleryLauncher =
                    rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) { uri ->
                        uri?.let {
                            cropImage.launch(
                                options(uri = uri) {
                                    setGuidelines(CropImageView.Guidelines.ON)
                                    setOutputCompressFormat(Bitmap.CompressFormat.PNG)
                                }
                            )
                        }
                    }

                CaptureProfilePhoto()
                Image(
                    painter = painterResource(id = R.drawable.add_new_address),
                    contentDescription = "",
                    modifier = Modifier
                        .offset(y = -15.dp)
                        .clickable {
                            if (checkPermissions()) {
                                mImageType = 1
                                openSheetCameraGallery1(
                                    onCameraClick = {
                                        cameraLauncher.launch(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
                                    },
                                    onGalleryClick = { galleryLauncher.launch("image/*") },
                                    onPdfClick = {}
                                )

                            } else {
                                requestPermissions()
                            }
                        }
                )
            }

//            ProfileImageAndEditButton2()
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
                    .background(Color(0xFFFFFFFF)), // Background color of the screen
                contentAlignment = Alignment.Center
            ) {
                Spacer(Modifier.height(100.dp))
                Column(
                    modifier = Modifier
                        // This adds padding around the Column
                        .background(
                            Color(0xFFF6F6F6),
                            RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()) // Padding inside the Column
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    var number by remember { mutableStateOf(value = "") }
                    //ProfileImage()
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.background(
                            Color.White, shape = RoundedCornerShape(10.dp)
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        TextField(
                            value = retrieveData?.mobileNumber.toString(),
                            onValueChange = { newNumber -> number = newNumber },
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
                            readOnly = true,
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
                    TextField(
                        value = fullName,
                        onValueChange = { fullName = it.take(50) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        placeholder = {
                            Text(
                                "Enter Full Name",
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.gray_9D9D9D),
                            )
                        },

                        textStyle = TextStyle(
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.text_black)
                        ),

                        shape = RoundedCornerShape(10.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            KeyboardCapitalization.Words,
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        )
                    )
                    Spacer(Modifier.height(8.dp))

                    val entry1 = Pair(stringResource(R.string.select_gender), "Select Gender")
                    val entry2 = Pair(stringResource(R.string.male), "Male")
                    val entry3 = Pair(stringResource(R.string.female), "Female")
                    val entry4 = Pair(stringResource(R.string.other), "Other")


                    var selectedGender by remember { mutableStateOf(entry1.first) }
                    var selectedGenderInt by remember { mutableStateOf(if (retrieveData?.genderType.toString() != "null") retrieveData?.gender else 1) }

                    SampleSpinner(
                        list = listOf(entry1, entry2, entry3, entry4),
                        preselected = entry1,
                        onSelectionChanged = { selected ->
                            selectedGender = selected.first // Update selected value
                            if (selectedGender.equals("Male")) {
                                selectedGenderInt = 1
                            } else if (selectedGender.equals("Female")) {
                                selectedGenderInt = 2
                            } else {
                                selectedGenderInt = 3
                            }
                        }
                    )

                    DatePickerComponent(
                        enterDOB = enterDOB,
                        onDobChange = {
                            enterDOB = it
                        }) {

                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    CommonTextView(stringResource(R.string.height_in_cm), Font(R.font.montserrat_semibold))
                    Spacer(Modifier.height(8.dp))
                    TextField(
                        value = height.toString(),
                        onValueChange = { height = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        placeholder = {
                            Text(
                                stringResource(R.string.enter_height),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp,
                                color = Color(0XFF9D9D9D)
                            )
                        },
                        textStyle = TextStyle(
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.text_black)
                        ),

                        shape = RoundedCornerShape(10.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        )
                    )
                    Spacer(Modifier.height(8.dp))

                    // ProfileTextField(Font(R.font.montserrat_regular), "Enter Height")
                    CommonTextView(text = stringResource(R.string.weight_in_kg), font = Font(R.font.montserrat_semibold))
                    TextField(
                        value = weight.toString(),
                        onValueChange = { weight = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        placeholder = {
                            Text(
                                stringResource(R.string.enter_weight),
                                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                                fontSize = 12.sp,
                                color = Color(0XFF9D9D9D)
                            )
                        },
                        textStyle = TextStyle(
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.text_black)
                        ),

                        shape = RoundedCornerShape(10.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        )
                    )
                    Spacer(Modifier.height(24.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly, // Space between the buttons
                        verticalAlignment = Alignment.CenterVertically // Aligns buttons vertically in the center
                    ) {
                        // First Button
                        Button(
                            onClick = {
                                startActivity(Intent(context, DeleteAccount::class.java))
                            },

                            modifier = Modifier
                                .weight(1f) // Share the space equally between two buttons
                                .width(50.dp)
                                .height(45.dp)
                                .padding(end = 4.dp), // Space between two buttons

                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(id = R.color.red)
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text(
                                stringResource(R.string.delete_account), // Button text
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                            )
                        }

                        // Second Button
                        Button(
                            onClick = {
                                // Add functionality for the second button here
                                // For example, you can add a different action or navigate to another screen

                                if (validation(
                                        fullName,
                                        enterDOB,
                                        height.toString(),
                                        weight.toString(),
                                        viewModel.mProfileImgUrl.value,
                                        selectedGender
                                    )
                                ) {
                                    if (NetworkUtil.isConnectionAvailable(context)) {
                                        viewModel.updateUserProfile(
                                            UserProfileRequest(
                                                fullName,
                                                height.toString(),
                                                weight.toString(),
                                                profileImage = viewModel.mProfileImgUrl.value,
                                                enterDOB,
                                                selectedGenderInt ?: 1
                                            ),
                                            SharedPreference.get(this@ProfileCreation2Activity).accessToken
                                        )
                                        viewModel.progress2.value = true

                                    }
                                }

//                                showToast("$fullName,$enterDOB,$height,$weight,${viewModel.mProfileImgUrl.value}," +
//                                        "$selectedGenderInt,${SharedPreference.get(this@ProfileCreation2Activity).accessToken}")
                            },
                            modifier = Modifier
                                .weight(1f) // Share the space equally between two buttons
                                .width(50.dp)
                                .height(45.dp)
                                .padding(start = 4.dp), // Space between two buttons
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(id = R.color.app_color) // Button color (example)
                            ),
                            shape = RoundedCornerShape(24.dp) // Button shape
                        ) {
                            Text(
                                stringResource(R.string.save), // Button text (example)
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_regular))
                            )
                        }
                    }

                    /*  Button(
                          onClick = {
                              if (validation(fullName ,enterDOB,height,weight,viewModel.mProfileImgUrl.value,selectedGender)) {
                                  viewModel.uploadUserProfile(
                                      UserProfileRequest(
                                          fullName,
                                          height,
                                          weight,
                                          profileImage = viewModel.mProfileImgUrl.value,
                                          enterDOB,
                                          selectedGenderInt
                                      ),
                                      SharedPreference.get(this@ProfileCreation2Activity).accessToken
                                  )
                              }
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
                          Text(
                              "Continue", fontSize = 14.sp,
                              fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                          )
                      }*/
                }
            }
        }
    }
}


@Composable
fun DatePickerComponent(
    enterDOB: String,
    onDobChange: (String) -> Unit,
    onDobChangeTimeStamp: (String) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color.White, shape = RoundedCornerShape(10.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        val context = LocalContext.current

        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            context, { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
                onDobChange("$dayOfMonth/${month + 1}/$year")
                if (dayOfMonth < 10) {
                    if (month < 10) {
                        onDobChange("0$dayOfMonth/0${month + 1}/$year")
                        val dobTimeStamp =
                            onDobChangeTimeStamp("0$dayOfMonth/0${month + 1}/$year")
                        onDobChangeTimeStamp(dobTimeStamp.toString())
                    } else {
                        onDobChange("0$dayOfMonth/${month + 1}/$year")
                        val dobTimeStamp =
                            onDobChangeTimeStamp("0$dayOfMonth/${month + 1}/$year")
                        onDobChangeTimeStamp(dobTimeStamp.toString())
                    }
                } else {
                    if (month < 10) {
                        onDobChange("$dayOfMonth/0${month + 1}/$year")
                        val dobTimeStamp =
                            onDobChangeTimeStamp("$dayOfMonth/0${month + 1}/$year")
                        onDobChangeTimeStamp(dobTimeStamp.toString())
                    } else {
                        onDobChange("$dayOfMonth/${month + 1}/$year")
                        val dobTimeStamp =
                            onDobChangeTimeStamp("$dayOfMonth/${month + 1}/$year")
                        onDobChangeTimeStamp(dobTimeStamp.toString())
                    }
                }


            }, year, month, day
        )
        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

        DatePickerText(enterDOB, datePickerDialog)
        Image(
            painter = painterResource(id = R.drawable.calendar),
            contentDescription = "",
            modifier = Modifier
                .clickable {
                    datePickerDialog.show()
                })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
private
@Composable
fun ProfileTextField(
    font: Font, label: String,
    hasDropdown: Boolean = false,
    icon: ImageVector? = null,
    height: String,
) {

    var text by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    TextField(
        value = height,
        onValueChange = { height },
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        placeholder = {
            Text(
                label,
                fontFamily = FontFamily(font),
                fontSize = 12.sp,
                color = Color(0XFF9D9D9D)
            )
        },
        textStyle = TextStyle(
            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
            fontSize = 12.sp,
            color = colorResource(id = R.color.text_black)
        ),

        shape = RoundedCornerShape(10.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            KeyboardCapitalization.Words,
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Next
        )
    )
    Spacer(Modifier.height(8.dp))
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DatePickerText(enterDOB: String, datePickerDialog: DatePickerDialog) {
    if (enterDOB.contains("/")) {
        Text(
            text = enterDOB,
            modifier = Modifier
                .clickable {
                    datePickerDialog.show()
                }
                .padding(top = 16.dp, bottom = 16.dp, start = 0.dp, end = 16.dp),
            style = androidx.compose.ui.text.TextStyle(
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                fontSize = 12.sp,
                color = colorResource(id = R.color.black_161616)
            ))
    } else {
        val timestamp = enterDOB.toLongOrNull() ?: System.currentTimeMillis()

        Text(
            text = formatTimestampToDateString(timestamp),
            modifier = Modifier
                .clickable { datePickerDialog.show() }
                .padding(top = 16.dp, bottom = 16.dp, start = 0.dp, end = 16.dp),
            style = TextStyle(
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                fontSize = 12.sp,
                color = colorResource(id = R.color.black_161616)
            )
        )
    }
}

/*@Composable
fun SampleSpinner(
    list: List<Pair<String, String>>,
    preselected: Pair<String, String>,
    onSelectionChanged: (selection: Pair<String, String>) -> Unit
) {
    var selected by remember { mutableStateOf(preselected) }
    var expanded by remember { mutableStateOf(false) } // initial value
    Box {
        Column {
            CommonProfileTextFieldSpinner(
                label = "",
                selectedFirst = selected.first,
                hasDropdown = true,
                icon = null,
                dropdownIcon = painterResource(id = R.drawable.down)
                )
            DropdownMenu(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                expanded = expanded,
                onDismissRequest = { expanded = false },
            ) {
                list.forEach { entry ->
                    DropdownMenuItem(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            selected = entry
                            expanded = false
                        },
                        text = {
                            Text(
                                text = (entry.first),
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .align(Alignment.Start)
                            )
                        }
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier
                .matchParentSize()
                .background(Color.Transparent)
                .padding(10.dp)
                .clickable(onClick = { expanded = !expanded }
                )
        )
    }
}*/


@Composable
fun SampleSpinner(
    list: List<Pair<String, String>>,
    preselected: Pair<String, String>,
    onSelectionChanged: (selection: Pair<String, String>) -> Unit
) {
    var selected by remember { mutableStateOf(preselected) }
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val retreveData = getUserFromPreferences(context)
    var gender by remember { mutableStateOf(if (retreveData?.genderType.toString() != "null") retreveData?.genderType.toString() else selected.first) }


    Box {
        Column {
            CommonProfileTextFieldSpinner(
                label = "",
                selectedFirst = gender,
                hasDropdown = true,
                icon = null,
                dropdownIcon = painterResource(id = R.drawable.down)
            )
            DropdownMenu(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .background(color = Color.White),
                expanded = expanded,
                onDismissRequest = { expanded = false },
            ) {
                list.forEach { entry ->
                    DropdownMenuItem(
                        modifier = Modifier.fillMaxWidth(),

                        onClick = {
                            selected = entry
                            expanded = false
                            gender = entry.first
                            onSelectionChanged(selected) // Notify parent about the selection change
                        },
                        text = {
                            Text(
                                text = (entry.first),
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .align(Alignment.Start)
                            )
                        }
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier
                .matchParentSize()
                .background(Color.Transparent)
                .padding(10.dp)
                .clickable(onClick = { expanded = !expanded })
        )
    }
}







