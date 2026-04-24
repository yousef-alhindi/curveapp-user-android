package com.fluper.curve_user_android.ui.m6

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.abi.simplecountrypicker.DialogCountryPicker
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.databinding.LayoutMigrateBinding
import com.fluper.curve_user_android.databinding.LayoutOrderplacedBinding
import com.fluper.curve_user_android.request.MigrateRequest
import com.fluper.curve_user_android.ui.m4.showDialogSavedAddressMigrate
import com.fluper.curve_user_android.ui.registration.bottom.BottomNavigationActivity
import com.fluper.curve_user_android.util.ErrorUtil
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel
import com.fluper.curve_user_android.viewmodel.M1ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MigratePackage(navController: NavHostController,
                   foodViewModel: FoodPackageViewModel,
                   viewModel: M1ViewModel) {
    val context = LocalContext.current
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        (context as Activity).window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS)
    } else {
        @Suppress("DEPRECATION") (context as Activity).window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    (context as Activity).window.statusBarColor = ContextCompat.getColor(context as Activity, R.color.hhhh)
    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val migarteResponse by foodViewModel.migrateResponse.observeAsState()

   foodViewModel.error.observe((context as BottomNavigationActivity)){
       ErrorUtil.showError(context,it)
   }

    if(migarteResponse?.status==true){
        migarteResponse?.status =false
        SharedPreference.get(context).addresslabelMigrate=""
        SharedPreference.get(context).addressDetailsMigrate=""
        SharedPreference.get(context).migrateLatitude=""
        SharedPreference.get(context).migrateLLong=""
        showDialogPackageMigrated(context,navController)
    }

    BackHandler {
        SharedPreference.get(context).addresslabelMigrate=""
        SharedPreference.get(context).addressDetailsMigrate=""
        SharedPreference.get(context).migrateLatitude=""
        SharedPreference.get(context).migrateLLong=""
        navController.popBackStack()
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)) {
        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.White)) {

            var houseNo by remember { mutableStateOf("") }
            var buildingBlock by remember { mutableStateOf("") }
            var number by remember { mutableStateOf(value = SharedPreference.get(context).mobileNumber) }
            var countryCode by remember { mutableStateOf("") }

            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 30.dp, bottom = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Image(painter = painterResource(id = R.drawable.back),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 16.dp)
                        .size(16.dp)
                        .clickable {
                            SharedPreference.get(context).addresslabelMigrate = ""
                            SharedPreference.get(context).addressDetailsMigrate = ""
                            SharedPreference.get(context).migrateLatitude = ""
                            SharedPreference.get(context).migrateLLong = ""
                            navController.popBackStack()
                        })
                Text(
                    text = stringResource(R.string.migrate),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                Text(
                    "",
                    fontSize = 10.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            }


            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.enter_details),
                style = TextStyle(color = Color.Black),
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 20.dp),
                fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .padding(start = 20.dp, end = 20.dp)
                    .background(color = Color.White)) {
                TextField(value = houseNo,
                    onValueChange = {
                        houseNo = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    placeholder = {
                        Text(
                            stringResource(R.string.first_name),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.gray_9D9D9D),
                        )
                    },

                    textStyle = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black)),

                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF6F6F6),
                        unfocusedContainerColor = Color(0xFFF6F6F6),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next))

                Spacer(modifier = Modifier.height(16.dp))

                TextField(
                    value = buildingBlock,
                    onValueChange = { buildingBlock = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    placeholder = {
                        Text(
                            stringResource(R.string.last_name),
                            fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                            fontSize = 12.sp,
                            color = colorResource(id = R.color.gray_9D9D9D),
                        )
                    },

                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 12.sp,
                        color = colorResource(id = R.color.text_black)),

                    shape = RoundedCornerShape(10.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF6F6F6),
                        unfocusedContainerColor = Color(0xFFF6F6F6),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next))

                Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.background(
                            Color.White, shape = RoundedCornerShape(10.dp)),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start) 
                    {
                        TextField(value = number,
                            onValueChange = { newNumber -> number = newNumber },
                            textStyle = TextStyle(
                                fontSize = 12.sp,
                                color = Color(0XFF9D9D9D),
                                fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),

                            placeholder = {
                                Text(
                                    stringResource(R.string.enter_mobile_number),
                                    color = colorResource(id = R.color.gray_9D9D9D),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Start,
                                    style = TextStyle(
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily(Font(R.font.montserrat_regular))),
                                )

                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF6F6F6),
                                unfocusedContainerColor = Color(0xFFF6F6F6),
                                disabledContainerColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions.Default.copy(
                                keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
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
                                        )
                                        VerticalDivider(
                                            modifier = Modifier
                                                .width(1.dp)
                                                .padding(vertical = 8.dp),
                                            color = colorResource(id = R.color.line_color))
                                        Spacer(
                                            modifier = Modifier.padding(
                                                horizontal = 5.dp, vertical = 5.dp))

                                    }
                                }
                            })

                }
                
                Spacer(modifier = Modifier.height(16.dp))

                if(SharedPreference.get(context).addressDetailsMigrate.equals("")){
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            viewModel.aaddressClick.value = "migrate"
                            // navController.navigate("saved_address")
                            navController.navigate("location_migrate")

                        }, verticalAlignment = Alignment.CenterVertically) {
                        Image(painter = painterResource(id = R.drawable.add_address), contentDescription = null,
                            modifier = Modifier.size(30.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Add Address", style = TextStyle(color = Color(0xFF33BD8C)) ,fontSize =12.sp, fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    }
                }else{
                    Row(modifier = Modifier
                        .padding(start = 0.dp, end = 16.dp, top = 10.dp, bottom = 10.dp)
                        .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp))
                    {
                        Image(
                            painter = painterResource(id = R.drawable.location_checkout),
                            contentDescription = null,
                            modifier = Modifier.size(30.dp))
                        Column(modifier = Modifier.fillMaxWidth(),
                            verticalArrangement     = Arrangement.spacedBy(8.dp),
                            horizontalAlignment = Alignment.Start) {


                            var addressLab = "Home"
                            if (SharedPreference.get(context).addresslabelMigrate.equals("3")) {
                                addressLab = "Other"
                            } else if (SharedPreference.get(context).addresslabelMigrate.equals("2")) {
                                addressLab = "Work"
                            } else {
                                addressLab = "Home"
                            }

                            Text(text = addressLab?:"",
                                color = Color(0xFF051117),
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_regular))))

                            Text(text = "${SharedPreference.get(context).addressDetailsMigrate?:""}",
                                color = Color(0xFF33BD8C),
                                style = TextStyle(fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.montserrat_semibold))),
                                modifier = Modifier.clickable {

                                })
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        Log.d("TAG", "MigratePackage:Model $houseNo,$buildingBlock,$number ,${foodViewModel.packageOrderID.value},${foodViewModel.restId.value}")

                        if(number!=null  && !number.equals("") && SharedPreference.get(context).addressDetailsMigrate!=null ) {
                            val model = MigrateRequest(
                                SharedPreference.get(context).addressDetailsMigrate,
                                SharedPreference.get(context).addresslabelMigrate,
                                "",
                                "+965",
                                houseNo,
                                buildingBlock,
                                "",
                                buildingBlock,
                                SharedPreference.get(context).migrateLatitude,
                                SharedPreference.get(context).migrateLLong,
                                number,
                                SharedPreference.get(context).migrateLRemark,
                                foodViewModel.restId.value,
                                foodViewModel.packageOrderID.value)

                            Log.d("TAG", "MigratePackPackageage:${SharedPreference.get(context).accessToken},$model")
                            foodViewModel.migratePackage(
                                SharedPreference.get(context).accessToken,
                                model)
                        }
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 0.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0XFF33BD8C))) {
                    Text(
                        text = stringResource(R.string.send_link),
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


fun showDialogPackageMigrated(context: Context, navHostController: NavHostController) {
    val binding = LayoutMigrateBinding.inflate(LayoutInflater.from(context))
    val mBuilder = AlertDialog.Builder(context).setView(binding.root).create()
    mBuilder.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))
    mBuilder.setCancelable(false)
    mBuilder.show()

    CoroutineScope(Dispatchers.Main).launch {
        delay(3000)
        mBuilder.dismiss()
        val intent = Intent(context, BottomNavigationActivity::class.java).apply {
            putExtra("typeNavPackage", "package")
            putExtra("bottomshow","yes")
        }
        context.startActivity(intent)
        (context as Activity).finishAffinity()
    }
}
