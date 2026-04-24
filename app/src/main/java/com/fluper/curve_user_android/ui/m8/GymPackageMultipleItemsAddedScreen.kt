package com.fluper.curve_user_android.ui.m8

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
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
import com.fluper.curve_user_android.response.GymMultipleItemsResponse
import com.fluper.curve_user_android.response.RestaurantMultiplePackagessCartResponse
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.ui.m3.RastaurantBannerOfferScreen
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.viewmodel.FoodPackageViewModel

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun GymPackageItemsAddedScreen(context: Activity, navHostController: NavHostController, viewModel: FoodPackageViewModel){

    LaunchedEffect(Unit) {
        CustomLoader.showLoader(context)
        viewModel.gymMultipleItems(SharedPreference.get(context).accessToken)
    }

    Surface(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)
        .padding(top = 40.dp) ) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

        val restaurantList  by viewModel.gymMultipleItemsResponse.observeAsState()
        val removeRestPackages  by viewModel.deleteRestPackagesResponse.observeAsState()

        if(removeRestPackages?.success==true){
            removeRestPackages?.success=false
            CustomLoader.showLoader(context)
            viewModel.gymMultipleItems(SharedPreference.get(context).accessToken)
        }

        Log.d("TAG", "AdminPackageItemsAddedScreen:Type ${viewModel.typeFrom.value} ")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {

                Image(painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .size(18.dp)
                        .clickable(
                            interactionSource = MutableInteractionSource(),
                            indication = null,
                            enabled = true
                        ) {
                            backDispatcher?.onBackPressed()
                        })

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center) {
                    Text(
                        text = stringResource(R.string.items_added),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold))))
                }
            }

            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = Color.White)
                    .shadow(
                        elevation = 3.dp, shape = RectangleShape, clip = false
                    ))

            if (restaurantList?.data.isNullOrEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = stringResource(R.string.empty_cart),
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 16.sp)
                }
            } else
            {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 2000.dp)) {
                    if (restaurantList?.data?.size!! > 0)
                    {
                        items(restaurantList?.data?.size?:0) { index ->
                            val itemList = restaurantList?.data?.get(index)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .background(Color.White, shape = RoundedCornerShape(10.dp))
                                    .border(
                                        BorderStroke(1.dp, Color(0XFFE8E8E8)),
                                        shape = RoundedCornerShape(10.dp)
                                    )) {
                                Column(
                                    modifier = Modifier.fillMaxWidth()) {
                                    // Main content of the item in a Row
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically) {
                                        // Image
                                        AsyncImage(
                                            model =if(!itemList?.gymId?.addressDetails?.gymLogo.isNullOrEmpty()) itemList?.gymId?.addressDetails?.gymLogo else R.drawable.image_restaurant ,
                                            contentDescription = "",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .width(60.dp)
                                                .height(60.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(color = Color(0xFFD5D0D0)))

                                        // Spacer between Image and Text
                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column(
                                            modifier = Modifier.weight(1f)) {
                                            // Title
                                            Text(
                                                text = itemList?.gymId?.name?:"",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333))

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Text(
                                                    text = itemList?.packageId?.name?:"",
                                                    fontSize = 10.sp,
                                                    color = Color(0xFF333333),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium)))
                                            }
                                        }

                                        // Spacer between Texts and Price
                                        Spacer(modifier = Modifier.width(8.dp))

                                        // Column for Price and Delete Icon
                                        Column(horizontalAlignment = Alignment.End) {
                                            Image(painter = painterResource(id = R.drawable.delete),
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .size(32.dp)
                                                    .clickable {
                                                        showDialogDeleteItemAdmindPackage(
                                                            context,
                                                            viewModel,
                                                            itemList
                                                        )
                                                    })

                                            Spacer(modifier = Modifier.height(25.dp))

                                            // Price
                                            Text(
                                                text = stringResource(
                                                    id = R.string.kd_,
                                                    itemList?.amount ?: "0"
                                                ),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                color = Color(0xFF333333))
                                        }
                                    }

                                    // Horizontal Divider separating content and buttons
                                    HorizontalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0XFFE8E8E8),
                                        modifier = Modifier // Add padding for alignment
                                    )

                                    Row(
                                        modifier = Modifier
                                            .padding(
                                                top = 8.dp,
                                                bottom = 8.dp,
                                                start = 16.dp,
                                                end = 16.dp
                                            )
                                            .fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = {
                                                (context as OrderFoodActivity).restaurantPackageId = itemList?.gymId?._id.toString()
                                                navHostController.navigate("gym_details") {
                                                    popUpTo("gym_details") {
                                                        inclusive = true
                                                    }
                                                }
                                               // navHostController.navigate("package_details")
                                            },
                                            modifier = Modifier
                                                .width(150.dp)
                                                .weight(1f),
                                            shape = RoundedCornerShape(20.dp),
                                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                containerColor = Color(0XFFEEEEEE)),
                                            contentPadding = PaddingValues(10.dp)) {
                                            Text(
                                                text = stringResource(R.string.view_package),
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color.Black)
                                        }

                                        // View Cart Button
                                        Button(
                                            onClick = {
                                                viewModel.packageId.value = itemList?._id.toString()
                                                (context as OrderFoodActivity).restaurantPackageId = itemList?._id.toString()
                                                navHostController.navigate("gym_cart_screen")
                                            },
                                            modifier = Modifier
                                                .width(150.dp)
                                                .weight(1f),

                                            shape = RoundedCornerShape(20.dp),
                                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                containerColor = Color(0XFF33BD8C)),
                                            contentPadding = PaddingValues(10.dp)) {
                                            Text(
                                                text = stringResource(id =R.string.view_cart),
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color.White)
                                        }
                                    }
                                }
                            }
                            Divider(modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .background(color = Color(0xFFF6F6F6)))
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("MissingInflatedId")
fun showDialogDeleteItemAdmindPackage(context: Context,
                                      viewModel: FoodPackageViewModel,
                                      restaurantList: GymMultipleItemsResponse.Data?
) {
    val dialog = android.app.AlertDialog.Builder(context).create()
    val v = LayoutInflater.from(context).inflate(R.layout.logout_delete, null)

    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.apply {
        setView(v)
        setCancelable(false)

        val btnCancel = v.findViewById<AppCompatButton>(R.id.cancel)
        val btnAccept = v.findViewById<AppCompatButton>(R.id.accept)
        val heading = v.findViewById<TextView>(R.id.timeoutHeading)
        val image = v.findViewById<ImageView>(R.id.textView3)
        image.setImageDrawable(context.getDrawable(R.drawable.delete_ic))
        heading.setText(context.getString(R.string.are_you_sure_you_want_to_delete_this_items))
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }
        btnAccept.setOnClickListener {
            dialog.dismiss()
            val activityContext = context as? Activity
           activityContext?.let {
                CustomLoader.showLoader(context as Activity)
                viewModel.deleteGymPackages(restaurantList?._id.toString(),SharedPreference.get(context).accessToken)
            }
        }
    }.show()
}