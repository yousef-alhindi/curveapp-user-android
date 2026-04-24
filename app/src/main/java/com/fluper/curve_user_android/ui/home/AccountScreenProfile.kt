package com.fluper.curve_user_android.ui.home

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import androidx.compose.ui.unit.LayoutDirection
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.UserProfileSaveModel
import com.fluper.curve_user_android.request.getUserFromPreferences
import com.fluper.curve_user_android.request.saveUserToPreferences
import com.fluper.curve_user_android.ui.m10A.Aboutus
import com.fluper.curve_user_android.ui.m10A.Faqs
import com.fluper.curve_user_android.ui.registration.ui.login.NumberLoginActivity
import com.fluper.curve_user_android.ui.registration.ui.login.ProfileCreation2Activity
import com.fluper.curve_user_android.ui.registration.ui.login.startActivity
import com.fluper.curve_user_android.ui.theme.Curve_User_androidTheme
import com.fluper.curve_user_android.ui.uat.ChangeLanguageActivity
import com.fluper.curve_user_android.ui.uat.CustomerScreen
import com.fluper.curve_user_android.ui.uat.LoyaltyRewardsScreen
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.rateApp
import com.fluper.curve_user_android.util.shareApp
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.M1ViewModel


@Composable
fun AccountScreenProfile(viewModel: M1ViewModel, navHostController: NavHostController) {
    val context = LocalContext.current
    var scroll = rememberScrollState()

    val retrieveData = getUserFromPreferences(context)

    Log.d("retrieveData", "retrieveData: $retrieveData")


    MaterialTheme {
        Curve_User_androidTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                Column {
                    //TopSection(context,viewModel)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(colorResource(id = R.color.app_color))
                            .padding(top = 40.dp, bottom = 15.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.my_account),
                            style = TextStyle(
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                fontSize = 14.sp,
                                color = colorResource(id = R.color.white),
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.align(Alignment.Center)
                        )
                        val userExist = SharedPreference.get(context).userExist
                        if (userExist) {
                            imageView(
                                image = R.drawable.logout,
                                modifier1 = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = 16.dp)
                                    .clickable {
                                        showLogoutDialog(context = context, viewModel)
                                    })
                        }
                    }
                    Box(
                        modifier = Modifier
                            .verticalScroll(scroll)
                            .padding(16.dp)
                    ) {
                        Column {
                            val userexist = SharedPreference.get(context).userExist
                            if (userexist) {
                                ProfileCard(context, retrieveData)
                            } else {
                                ProfileCardGuestUser(context = context)
                            }
                            CardSelect(navHostController)
                            SupportFeatures(context)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TopSection(context: Context, viewModel: M1ViewModel) {
    androidx.compose.material.TopAppBar(
        backgroundColor = colorResource(id = R.color.app_color),
        elevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 30.dp),
        // Constrain the height
        title = {
            Text(
                text = stringResource(R.string.my_account),
                style = TextStyle(
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                    fontSize = 14.sp,
                    color = colorResource(id = R.color.white),
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.fillMaxWidth()
            )
        },
        navigationIcon = {
//            imageView(
//                image = R.drawable.back_btn,
//                modifier1 = Modifier.clickable { /* Handle back press */ }
//            )
        },

        actions = {
            val userExist = SharedPreference.get(context).userExist
            if (userExist) {
                imageView(
                    image = R.drawable.logout,
                    modifier1 = Modifier
                        .padding(end = 16.dp)
                        .clickable {
                            showLogoutDialog(context = context, viewModel)
                        }
                )
            }
        }
    )
}

@Composable
fun imageView(image: Int, modifier1: Modifier = Modifier) {
    Image(
        painter = painterResource(id = image),
        contentDescription = null,
        modifier = modifier1.size(30.dp)
    )
}

@Composable
fun ProfileCard(context: Context, retrieveData: UserProfileSaveModel?) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {

                AsyncImage(
                    model = if (retrieveData?.profileImage.isNullOrEmpty()) R.drawable.user_ic else retrieveData?.profileImage,
                    placeholder = painterResource(id = R.drawable.user_ic),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = retrieveData?.fullName ?: stringResource(R.string.guest_user),
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
//                    TextWithIconAndText(
//                        painterResource(id = R.drawable.email),
//                        text = "abc@gmail.com"
//                    )
//                    Spacer(modifier = Modifier.height(4.dp))
                    val cuntryCode = retrieveData?.countryCode ?: ""
                    val mobileNumber = retrieveData?.mobileNumber ?: ""

                    TextWithIconAndText(
                        painterResource(id = R.drawable.profile_call),
                        text = cuntryCode + "-" + mobileNumber
                    )
                }
            }

            IconButton(
                onClick = {
                    val userExist = SharedPreference.get(context).userExist
                    if (userExist) {
                        context.startActivity(Intent(context, ProfileCreation2Activity::class.java))
                    } else {
                        showToastC(
                            context,
                            context.getString(R.string.please_login_the_existing_user)
                        )
                    }
                },
                modifier = Modifier
                    .padding(top = 12.dp)
                    .size(24.dp)
                    .align(Alignment.TopEnd)
                    .clip(CircleShape)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile_edit),
                    contentDescription = "edit",
                )
            }
        }
    }
}

@Composable
fun ProfileCardGuestUser(context: Context) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Profile Image
                AsyncImage(
                    model = R.drawable.user_ic, // Add your image URL here
                    placeholder = painterResource(id = R.drawable.user_ic),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)

                )

                Spacer(modifier = Modifier.width(16.dp))

                // Text and Button Column
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    // Text and Button Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Text on the left
                        Text(
                            text = stringResource(R.string.guest_user),
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                            )
                        )

                        // Login Button on the right
                        Button(
                            onClick = {
                                context.startActivity(
                                    Intent(context, NumberLoginActivity::class.java)
                                )
                            },
                            modifier = Modifier
                                .height(36.dp), // Adjust height as needed
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))
                        ) {
                            Text(
                                text = stringResource(R.string.login),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                fontSize = 14.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun GuestUserLogin() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Row to align text and button horizontally
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Text on the left
            Text(
                text = stringResource(R.string.guest_user),
                style = TextStyle(
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))
                )
            )

            // Login button on the right
            Button(
                onClick = { /* Handle login action */ }
            ) {
                Text(text = stringResource(R.string.login))
            }
        }

        // Spacer below the row
        Spacer(modifier = Modifier.height(4.dp))
    }
}

@Composable
fun TextWithIconAndText(icon: Painter, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,

        ) {
        Image(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            style = TextStyle(
                fontSize = 12.sp,
                color = colorResource(id = R.color.textbalck),
                fontFamily = FontFamily(Font(R.font.montserrat_regular))
            )
        )
    }
}

@Composable
fun CardSelect(navHostController: NavHostController) {
    val context = LocalContext.current
    Box(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .background(
                color = colorResource(id = R.color.white_gray),
                shape = RoundedCornerShape(10.dp)
            )
            .graphicsLayer(alpha = 2f)

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Card(
                elevation = CardDefaults.cardElevation(4.dp),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clip(shape = RoundedCornerShape(10.dp))
                    .clickable {
                        startActivity(context, LoyaltyRewardsScreen::class)
                    },

                ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.loyalty_rewards),
                        contentDescription = null,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(color = colorResource(id = R.color.white))
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.loyalty_rewards), style = TextStyle(
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.text_black),
                            fontFamily = FontFamily(Font(R.font.montserrat_medium))
                        )
                    )
                }
            }

            // Row with two Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // First Column Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                        .clip(shape = RoundedCornerShape(10.dp))
                        .clickable {
                            if (SharedPreference.get(context).isLogin) {
                                navHostController.navigate("favourites_screen")
                                // context.startActivity(Intent(context, WishlistScreen::class.java))
                            } else {
                                showToastC(context, context.getString(R.string.please_login))
                            }
                        }
                    ,
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.my_account_favorites),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(color = colorResource(id = R.color.white))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.favorites),
                            style = TextStyle(
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.text_black),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                            )
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .clip(shape = RoundedCornerShape(10.dp))
                        .clickable {
                            navHostController.navigate("saved_address")
                        },
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.my_account_saved_address),
                            contentDescription = null,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(color = colorResource(id = R.color.white))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.saved_addresses),
                            style = TextStyle(
                                fontSize = 12.sp,
                                color = colorResource(id = R.color.text_black),
                                fontFamily = FontFamily(Font(R.font.montserrat_medium))
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SupportFeatures(context: Context) {
    Column(modifier = Modifier.padding(bottom = 90.dp)) {


        MyCustomLayout(
            R.drawable.customer_support,
            stringResource(R.string.customer_support),
            context
        ) {
            startActivity(context, CustomerScreen::class)
        }
        Text(
            text = stringResource(R.string.static_contents),
            style = TextStyle(
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = colorResource(
                    id = R.color.text_black
                )
            ), modifier = Modifier.padding(start = 8.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        MyCustomLayout(
            icon = R.drawable.about_us,
            text = stringResource(R.string.about_us),
            context
        ) {
            startActivity(context, Aboutus::class)
        }
        MyCustomLayout(icon = R.drawable.faqs, text = stringResource(R.string.faqs), context) {
            startActivity(context, Faqs::class)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.settings),
            style = TextStyle(
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                color = colorResource(
                    id = R.color.text_black
                )
            ), modifier = Modifier.padding(start = 16.dp)
        )
        MyCustomLayout(
            icon = R.drawable.refer_earn,
            text = stringResource(R.string.refer_earn),
            context
        ) {
            shareApp(context)
        }
        MyCustomLayout(
            icon = R.drawable.change_language,
            text = stringResource(R.string.change_language),
            context
        ) {
            startActivity(context, ChangeLanguageActivity::class)
        }

        MyCustomLayout(
            icon = R.drawable.rate_app,
            text = stringResource(R.string.rate_app),
            context
        ) {
            rateApp(context)
        }
    }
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
            .clip(shape = RoundedCornerShape(10.dp))
            .graphicsLayer(alpha = 1f)
            .clickable {
                onClick()
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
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

@SuppressLint("MissingInflatedId")
fun showLogoutDialog(context: Context, viewModel: M1ViewModel) {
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
}