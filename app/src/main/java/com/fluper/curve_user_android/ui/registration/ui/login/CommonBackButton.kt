package com.fluper.curve_user_android.ui.registration.ui.login

// CommonComposables.kt
import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.widget.DatePicker
import android.widget.Toast
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.util.showToastC
import java.util.Calendar
import kotlin.reflect.KClass

@Composable
fun CommonBackButton(
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Color(0XFFF7F7F7))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painter = painterResource(id = img), contentDescription = "", Modifier.clickable {
            context.finish()
        })
        Spacer(modifier = Modifier.width(56.dp))
        Text(
            text = title,
            color = colorResource(id = textBlack),
            fontSize = 14.sp,
            maxLines = 1,
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold)))
        )
    }
}


@Composable
fun CommonBackButton1(
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int,
    imgN: Int,
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(8.dp)
            .background(Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = img),
            contentDescription = "",
            modifier = Modifier
                .clip(shape = RoundedCornerShape(50.dp))
                .clickable {
                    context.finish()
                }
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            color = colorResource(id = textBlack),
            fontSize = 14.sp,
            maxLines = 1,
            textAlign = TextAlign.Start,
            overflow = TextOverflow.Ellipsis,
            style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold)))
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(top = 12.dp, end = 12.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Image(
                painter = painterResource(id = imgN),
                contentDescription = "",
                modifier = Modifier
                    .clickable {
                        context.finish()
                    }
            )
        }
    }
    Divider(
        color = colorResource(id = R.color.grayish), // Set a shadow color
        thickness = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RectangleShape, // No shape for the divider
                clip = false
            )
    )
}

@Composable
fun CommonBackButton111(
    navHostController: NavHostController,
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int,
    imgN: Int
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(8.dp)
            .background(Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = img),
            contentDescription = "",
            modifier = Modifier.clickable {
                context?.onBackPressed()
            }
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            color = colorResource(id = textBlack),
            fontSize = 14.sp,
            maxLines = 1,
            textAlign = TextAlign.Start,
            overflow = TextOverflow.Ellipsis,
            style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold)))
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(top = 12.dp, end = 12.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Image(
                painter = painterResource(id = imgN),
                contentDescription = "",
                modifier = Modifier
                    .clickable {
                        context?.finish()
                    }
            )
        }
    }
    Divider(
        color = colorResource(id = R.color.grayish), // Set a shadow color
        thickness = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RectangleShape, // No shape for the divider
                clip = false
            )
    )
}


@Composable
fun CommonBackButton22(
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .zIndex(2f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFFF7F7F7)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween // Centers the text
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalArrangement = Arrangement.Start // Aligns image to start
            ) {
                Image(
                    painter = painterResource(id = img),
                    contentDescription = "",
                    modifier = Modifier
                        .clickable { context.finish() }
                        .padding(start = 16.dp) // Add padding for better touch targets
                )
            }

            Text(
                text = title,
                color = colorResource(id = textBlack),
                fontSize = 14.sp,
                maxLines = 1,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold))),
                modifier = Modifier
                    .weight(6f)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(end = 50.dp)
            )

            Spacer(modifier = Modifier.weight(1f)) // Placeholder for symmetry
        }

        Divider(
            color = Color(0xFFF7F7F7), // Set a shadow color
            thickness = 1.dp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun CommonBackButtonCompleteProfile(
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .zIndex(2f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0XFFF7F7F7)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween // Centers the text
        ) {
            Box(

                modifier = Modifier
                    .size(36.dp)
                    .weight(1f)
                    .fillMaxHeight(),

                ) {
                Image(
                    painter = painterResource(id = img),
                    contentDescription = "",
                    modifier = Modifier
                        .clickable { context.finish() }
                        .padding(start = 16.dp) // Add padding for better touch targets
                )


                Text(
                    text = title,
                    color = colorResource(id = textBlack),
                    fontSize = 14.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold))),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .wrapContentHeight()
                )
            }
        }

        Divider(
            color = Color(0XFFF7F7F7), // Set a shadow color
            thickness = 0.5.dp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Composable
fun CommonBackButtonProfile(
    title: String,
    context: Activity,
    img: Int,
    montserratSemibold: Int,
    textBlack: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .zIndex(2f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0XFFF7F7F7)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween // Centers the text
        ) {
            Box(

                modifier = Modifier
                    .size(36.dp)
                    .weight(1f)
                    .fillMaxHeight(),

                ) {
                Image(
                    painter = painterResource(id = img),
                    contentDescription = "",
                    modifier = Modifier
                        .clickable { context.finish() }
                        .padding(start = 16.dp) // Add padding for better touch targets
                )


                Text(
                    text = title,
                    color = colorResource(id = textBlack),
                    fontSize = 14.sp,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontFamily = FontFamily(Font(montserratSemibold))),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .wrapContentHeight()
                )
            }
        }

        Divider(
            color = Color(0XFFF7F7F7), // Set a shadow color
            thickness = 0.5.dp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Composable
fun CommonTextView(text: String, font: Font) {
    Box(
        modifier = Modifier
            .fillMaxWidth() // Ensures the Box fills the horizontal space
            .height(36.dp), // Sets the height of the Box
        contentAlignment = Alignment.CenterStart // Aligns the content to the start within the Box
    ) {
        Text(
            text = text,
            style = TextStyle(
                color = Color(0xFF333333), // Hexadecimal color #333333
                fontSize = 14.sp,
                fontFamily = FontFamily(font),
                textAlign = TextAlign.Left // Ensures the text aligns to the left
            ),
            modifier = Modifier
//                .padding(8.dp)
                .fillMaxWidth() // Text composable fills the maximum width
        )
    }

}

@Composable
fun CustomButton(text: String, onClick: @Composable () -> Unit) {
    Button(
        onClick = { onClick },
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Text(text, fontSize = 18.sp)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonProfileTextFieldToast(
    label: String,
    onClick: () -> Unit,
    hasDropdown: Boolean = false,
    icon: Painter? = null,
    dropdownIcon: Painter? = null  // New parameter for a custom dropdown icon
) {
    var text by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    var context = LocalContext.current
    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(label) },
        singleLine = true,
        leadingIcon = icon?.let {
            {
                Icon(
                    it,
                    contentDescription = "Leading Icon",
                    Modifier.size(20.dp),
                    tint = Color.Unspecified
                )
            }
        },
        trailingIcon = if (hasDropdown) {
            dropdownIcon?.let {
                {
                    Icon(
                        it,
                        contentDescription = "Dropdown",
                        Modifier.size(20.dp),
                        tint = Color.Unspecified
                    )
                }
            } ?: {
                // Fallback to default dropdown icon if custom icon is not provided
                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    Modifier.size(20.dp)
                )
            }
        } else null,
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent

        ),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(vertical = 4.dp)
            .clickable {
                // Show a toast when the TextField is clicked
                Toast
                    .makeText(context, "TextField clicked", Toast.LENGTH_SHORT)
                    .show()
            }
    )

    Spacer(Modifier.height(8.dp))
}

@Composable
fun CommonProfileTextField1(
    label: String,
    hasDropdown: Boolean = false,
    icon: Painter? = null,
    dropdownIcon: Painter? = null
) {
    var text by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    var context = LocalContext.current
    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(label) },
        singleLine = true,
        leadingIcon = icon?.let {
            {
                Icon(
                    it,
                    contentDescription = "Leading Icon",
                    Modifier.size(20.dp),
                    tint = Color.Unspecified
                )
            }
        },
        trailingIcon = if (hasDropdown) {
            dropdownIcon?.let {
                {
                    Icon(
                        it,
                        contentDescription = "Dropdown",
                        Modifier.size(20.dp),
                        tint = Color.Unspecified
                    )
                }
            } ?: {
                // Fallback to default dropdown icon if custom icon is not provided
                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    Modifier.size(20.dp)
                )
            }
        } else null,
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent

        ),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(vertical = 4.dp)
    )
    Spacer(Modifier.height(8.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonProfileTextFieldSpinner(
    label: String,
    selectedFirst: String,
    hasDropdown: Boolean = false,
    icon: Painter? = null,
    dropdownIcon: Painter? = null,
) {
    var text by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    /*value = (selected.first),
    onValueChange = { },
    label = {  },
    modifier = Modifier.fillMaxWidth(),
    trailingIcon =  {painterResource(id = R.drawable.down) },
    readOnly = true*/

    /*TextField(
        value = selectedFirst,
        onValueChange = {  },
        readOnly = true,
        label = { Text(label, color = colorResource(id = R.color.text_black))},
        singleLine = true,
        leadingIcon = icon?.let {
            { Icon(it, contentDescription = "Leading Icon", Modifier.size(20.dp),tint = Color.Unspecified)  }
        },
        placeholder = {
            Text(
                "Select Gender",
                color = colorResource(id = R.color.gray_9D9D9D),
                fontSize = 12.sp,
                textAlign = TextAlign.Start,
                style = TextStyle(
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular))
                ),
            )
        },
        trailingIcon = if (hasDropdown) {
            dropdownIcon?.let {
                { Icon(it, contentDescription = "Dropdown", Modifier.size(20.dp),tint = Color.Unspecified) }
            } ?: {
                // Fallback to default dropdown icon if custom icon is not provided
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown", Modifier.size(20.dp))
            }
        } else null,
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent

        ),
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(vertical = 4.dp)
    )*/

    TextField(
        value = selectedFirst,
        onValueChange = { },
        readOnly = true,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),

        textStyle = TextStyle(
            fontFamily = FontFamily(Font(R.font.montserrat_semibold)),
            fontSize = 12.sp,
            color = colorResource(id = R.color.text_black)
        ),

        placeholder = {
            Text(
                "Select Gender",
                fontFamily = FontFamily(Font(R.font.montserrat_regular)),
                fontSize = 12.sp,
                color = colorResource(id = R.color.gray_9D9D9D),
            )
        },

        shape = RoundedCornerShape(10.dp),
        trailingIcon = if (hasDropdown) {
            dropdownIcon?.let {
                {
                    Icon(
                        it,
                        contentDescription = "Dropdown",
                        Modifier.size(24.dp),
                        tint = Color.Unspecified
                    )
                }
            } ?: {
                // Fallback to default dropdown icon if custom icon is not provided
                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Dropdown",
                    Modifier.size(20.dp)
                )
            }
        } else null,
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

@Composable
fun CommonProfileTextField(
    font: Font,
    keyboardType: KeyboardType,
    label: String,
    value: String = "",
    hasDropdown: Boolean = false,
    icon: ImageVector? = null,
    onChange: (String) -> Unit
) {

    val focusManager = LocalFocusManager.current

    TextField(
        value = value,
        onValueChange = { newValue ->
            onChange(newValue)
        },
        placeholder = {
            Text(
                label,
                fontFamily = FontFamily(font),
                fontSize = 12.sp,
                color = Color(0XFF9D9D9D)
            )
        },
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            keyboardType = keyboardType,
            imeAction = ImeAction.Next
        ),
        singleLine = true,
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),

        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Color.Black
        ),

        shape = RoundedCornerShape(10.dp),
        textStyle = TextStyle(
            fontFamily = FontFamily(font),
            fontSize = 12.sp,
            color = Color(0XFF333333)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White, RoundedCornerShape(14.dp))
    )

    Spacer(Modifier.height(8.dp))
}


@Composable
fun CommonProfileTextFieldWeight(
    font: Font, keyboardType: KeyboardType, label: String,
    hasDropdown: Boolean = false,
    icon: ImageVector? = null, onChange: (String) -> Unit
) {

    var text by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    TextField(
        value = text,
        onValueChange = {
            text = it
            onChange(text)
        },
        placeholder = {
            Text(
                label,
                fontFamily = FontFamily(font),
                fontSize = 12.sp,
                color = Color(0XFF9D9D9D)
            )
        },
        keyboardOptions = KeyboardOptions(
            KeyboardCapitalization.Words,
            keyboardType = keyboardType,
            imeAction = ImeAction.Done
        ),
        singleLine = true,
        keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Color.Black

        ),

        shape = RoundedCornerShape(10.dp),
        textStyle = TextStyle(
            fontFamily = FontFamily(font),
            fontSize = 12.sp,
            color = Color(0XFF333333)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White, RoundedCornerShape(14.dp))// Custom cursor color

    )
    Spacer(Modifier.height(8.dp))
}

@Composable
fun RoundedButton(
    onClick: () -> Unit,
    buttonText: String,
    colors: ButtonColors = ButtonDefaults.buttonColors(containerColor = Color(0xFF33BD8C)),
    textColor: Color = Color.White,
    shape: Shape = RoundedCornerShape(20.dp)
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            // buttonColor= buttonColor.green,
            containerColor = Color(0xFF33BD8C),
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

fun startActivity(
    context: Context,
    destinationActivity: KClass<*>
    /* extras: Intent.() -> Unit = {}*/  // Default empty lambda for when no extras are needed
) {
    val intent = Intent(context, destinationActivity.java).apply {
        // extras()
    }
    context.startActivity(intent)
}

@Composable
fun ShowDatePicker(onDateSelected: (String) -> Unit) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    // Remembering the DatePickerDialog to prevent recreation on recompositions
    val datePickerDialog = remember {
        DatePickerDialog(context, { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
            onDateSelected("$dayOfMonth/${month + 1}/$year")
        }, year, month, day)
    }

    fun showDatePicker() {
        datePickerDialog.show()
    }
    showDatePicker()
}

