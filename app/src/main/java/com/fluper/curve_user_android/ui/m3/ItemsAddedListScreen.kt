package com.fluper.curve_user_android.ui.m3

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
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
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.ui.graphics.ColorFilter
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
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getColorStateList
import androidx.core.graphics.toColorInt
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.response.ResponseGetCart
import com.fluper.curve_user_android.ui.home.orderfood.OrderFoodActivity
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.toColorIntSafe
import com.fluper.curve_user_android.util.toColorIntWithAlpha
import com.fluper.curve_user_android.util.toColorSafe
import com.fluper.curve_user_android.viewmodel.M1ViewModel


@Composable
fun ItemsAddedListScreen(
    viewModel: M1ViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    context: Activity,
    navController: NavHostController
) {
    val cartData by viewModel.getCartData.observeAsState()
    val removeRestaurantCartResponse by viewModel.removeRestaurantCartResponse.observeAsState()
    LaunchedEffect(key1 = Unit) {
        viewModel.getCartData(SharedPreference.get(context).accessToken)
    }
    if (removeRestaurantCartResponse?.success == true) {
        viewModel.getCartData(SharedPreference.get(context).accessToken)
        removeRestaurantCartResponse?.success = false
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(top = 40.dp)
    ) {
        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .size(18.dp)
                        .clickable {
                            backDispatcher?.onBackPressed()
                        })

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.items_added),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    )
                }
            }

            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color = Color.White)
                    .shadow(
                        elevation = 3.dp, shape = RectangleShape,
                        clip = false
                    )
            )

            if (cartData?.data.isNullOrEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(R.string.empty_cart),
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                        fontSize = 16.sp
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 2000.dp)
                ) {
                    if (cartData?.data?.size!! > 0) {
                        items(cartData?.data?.size ?: 0) { index ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .background(Color.White, shape = RoundedCornerShape(10.dp))
                                    .border(
                                        BorderStroke(1.dp, Color(0XFFE8E8E8)),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                            ) {
                                // Use a Column to stack the main content and buttons vertically
                                Column(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    // Main content of the item in a Row
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Image
                                        AsyncImage(
                                            model = if (!cartData?.data?.get(index)?.restaurant?.addressDetails?.resLogo.toString()
                                                    .isNullOrEmpty()
                                            ) {
                                                cartData?.data?.get(index)?.restaurant?.addressDetails?.resLogo.toString()
                                            } else {

                                            },
                                            contentDescription = "",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .width(60.dp)
                                                .height(60.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(color = Color(0xFFD5D0D0))
                                        )

                                        // Spacer between Image and Text
                                        Spacer(modifier = Modifier.width(12.dp))

                                        // Column for Texts
                                        Column(
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            // Title
                                            Text(
                                                text = cartData?.data?.get(index)?.restaurant?.resName.toString(),
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
                                                color = Color(0xFF333333)
                                            )

                                            // Item Count
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = (cartData?.data?.get(index)?.items?.size
                                                        ?: 0).toString(),
                                                    fontSize = 13.sp,
                                                    color = Color(0xFF333333),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                )

                                                Text(
                                                    text = stringResource(R.string.items),
                                                    fontSize = 13.sp,
                                                    color = Color(0xFF9D9D9D),
                                                    fontFamily = FontFamily(Font(R.font.montserrat_medium))
                                                )
                                            }
                                        }

                                        // Spacer between Texts and Price
                                        Spacer(modifier = Modifier.width(8.dp))

                                        // Column for Price and Delete Icon
                                        Column(horizontalAlignment = Alignment.End) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = null,
                                                tint = cartData?.data?.get(index)?.restaurant?.colorCode
                                                    ?.toColorInt()
                                                    ?.let { Color(it) }
                                                    ?: Color.Black,
                                                modifier = Modifier
                                                    .size(25.dp)
                                                    .clickable {
                                                        showDialogDeleteItem(
                                                            context,
                                                            viewModel,
                                                            cartData?.data?.get(index)
                                                        )
                                                    }
                                            )

                                            Spacer(modifier = Modifier.height(25.dp))

                                            // Price
                                            Text(
                                                text = "KD ${cartData?.data?.get(index)?.amount}",
                                                fontSize = 14.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_bold)),
                                                color = Color(0xFF333333)
                                            )
                                        }
                                    }

                                    // Horizontal Divider separating content and buttons
                                    HorizontalDivider(
                                        thickness = 0.5.dp,
                                        color = Color(0XFFE8E8E8),
                                        modifier = Modifier // Add padding for alignment
                                    )

                                    // Row for Buttons at the bottom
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
                                        horizontalArrangement = Arrangement.spacedBy(8.dp) // Increase the space between buttons
                                    ) {
                                        // View Store Button
                                        Button(
                                            onClick = {
                                                (context as OrderFoodActivity).selectedId =
                                                    cartData?.data?.get(index)?.restaurant?._id.toString()
                                                navController.navigate("detail_food_screen")
                                            },
                                            modifier = Modifier
                                                .width(150.dp)
                                                .weight(1f), // Use equal weights to distribute space
//                                        .padding(
//                                            start = 8.dp,
//                                            end = 8.dp
//                                        ), // Adjust padding to compensate
                                            shape = RoundedCornerShape(20.dp),
                                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                containerColor = Color(0XFFEEEEEE)
                                            ),
                                            contentPadding = PaddingValues(10.dp)
                                        ) {
                                            Text(
                                                text = stringResource(R.string.view_store),
                                                fontSize = 13.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color.Black
                                            )
                                        }

                                        // View Cart Button
                                        Button(
                                            onClick = {
                                                (context as OrderFoodActivity).selectedId =
                                                    cartData?.data?.get(index)?.restaurant?._id.toString()
                                                navController.navigate("cart_screen")
                                            },
                                            modifier = Modifier
                                                .width(150.dp)
                                                .weight(1f),// Use equal weights to distribute space

                                            shape = RoundedCornerShape(20.dp),
                                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                                containerColor = cartData?.data?.get(index)?.restaurant?.colorCode.toColorSafe()
                                            ),
                                            contentPadding = PaddingValues(10.dp)
                                        ) {
                                            Text(
                                                text = stringResource(R.string.view_cart),
                                                fontSize = 13.sp,
                                                fontFamily = FontFamily(Font(R.font.montserrat_medium)),
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                            Divider(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(color = Color(0xFFF6F6F6))
                            )
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("MissingInflatedId")
fun showDialogDeleteItem(
    context: Context,
    viewModel: M1ViewModel,
    cartData: ResponseGetCart.Data?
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
        heading.setText("${context.getString(R.string.are_you_sure_you_want_to_delete_this_items)}")

            btnCancel.backgroundTintList = ColorStateList.valueOf(
                cartData?.restaurant?.colorCode.toColorIntSafe()
            )
            btnAccept.setTextColor(
                android.graphics.Color.parseColor(
                    if (cartData?.restaurant?.colorCode?.startsWith("#") == true)
                        cartData.restaurant.colorCode
                    else
                        "#${cartData?.restaurant?.colorCode}"
                )
            )
                btnAccept.backgroundTintList = ColorStateList.valueOf(
                cartData?.restaurant?.colorCode.toColorIntWithAlpha(0.2f)
            )
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnAccept.setOnClickListener {
            val activityContext = context as? Activity
            activityContext?.let {
                CustomLoader.showLoader(context)
                viewModel.removeRestaurantCartResponse(
                    cartData?.restaurant?._id.toString(), cartData?._id ?: "",
                    SharedPreference.get(context).accessToken
                )
                dialog?.dismiss()
            }
        }
    }.show()
}
