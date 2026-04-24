package com.fluper.curve_user_android.ui.uat

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.request.RaiseComplaintRequest
import com.fluper.curve_user_android.util.CustomLoader
import com.fluper.curve_user_android.util.SharedPreference
import com.fluper.curve_user_android.util.showToastC
import com.fluper.curve_user_android.viewmodel.GymViewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController


class RaiseComplaint : ComponentActivity() {

    private val viewModel: GymViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RaiseComplaintScreen(this, viewModel) }
    }
}

@Composable
fun RaiseComplaintScreen(context: RaiseComplaint, viewModel: GymViewModel) {

    val systemUiController = rememberSystemUiController()
    val isDarkTheme = isSystemInDarkTheme()
    SideEffect {
        systemUiController.setStatusBarColor(
            color = Color.White, darkIcons = true
        )
    }


    val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val context = LocalContext.current

    var selectedText by remember { mutableStateOf("") }
    var issueText by remember { mutableStateOf("") }

    observer(viewModel, context)

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .background(Color.White)
        ) {

            // ---------------- HEADER ---------------- //
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF7F7F7))
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.back),
                    contentDescription = "Back",
                    modifier = Modifier
                        .padding(8.dp)
                        .size(18.dp)
                        .clickable { backDispatcher?.onBackPressed() })

                Box(
                    modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.raise_complaint),
                        color = Color(0xFF333333),
                        fontSize = 14.sp,
                        style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                    )
                }
            }


            // ------------- MAIN CONTENT ------------- //
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 15.dp)
            ) {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = stringResource(R.string.service_type),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                )

                Spacer(modifier = Modifier.height(20.dp))


                // DROPDOWN FIXED CALL
                ServiceDropdown(
                    services = listOf("Food Order", "Cleaning", "Laundry", "Maintenance"),
                    selectedText = selectedText,
                    onSelect = { selected ->
                        selectedText = selected
                    })

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = stringResource(R.string.describe_your_issue),
                    color = Color(0xFF333333),
                    fontSize = 14.sp,
                    style = TextStyle(fontFamily = FontFamily(Font(R.font.montserrat_semibold)))
                )

                Spacer(modifier = Modifier.height(20.dp))

                IssueInputField(
                    onTextChange = { issue ->
                        issueText = issue
                    })

                Spacer(modifier = Modifier.height(30.dp))

                // ---------------- SUBMIT BUTTON ---------------- //

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF33BD8C), RoundedCornerShape(25.dp))
                        .clickable {

                            when {
                                selectedText.isEmpty() -> {
                                    showToastC(context, "Please select service")
                                    return@clickable
                                }

                                issueText.isEmpty() -> {
                                    showToastC(context, "Please Write Issue in detail")
                                    return@clickable
                                }

                                else -> viewModel.raiseComplaint(
                                    accessToken = SharedPreference.get(context).accessToken,
                                    request = RaiseComplaintRequest(
                                        service = "1",
                                        query = issueText,
                                        item = when (selectedText) {
                                            "Food Order" -> 1
                                            "Cleaning" -> 2
                                            "Laundry" -> 3
                                            "Maintenance" -> 4
                                            else -> 1
                                        }.toString()
                                    )
                                )
                            }
                        }
                        .padding(vertical = 15.dp)) {
                    Text(
                        text = "Submit",
                        color = Color.White,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

            }
        }
    }
}


// ---------------------- DROPDOWN ---------------------- //

@Composable
fun ServiceDropdown(
    services: List<String>, selectedText: String, onSelect: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(Color(0xFFF7F7F7), RoundedCornerShape(12.dp))
            .clip(shape = RoundedCornerShape(12.dp))
            .clickable { expanded = true }
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = if (selectedText.isEmpty()) "Select Service" else selectedText,
                color = if (selectedText.isEmpty()) Color(0xFFBFBFBF) else Color.Black,
                fontSize = 14.sp
            )

            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = Color(0xFF2EB58E),
                modifier = Modifier.size(24.dp)
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .width(300.dp)
                .background(Color.White)
        ) {

            services.forEach { service ->
                DropdownMenuItem(text = {
                    Text(text = service)
                }, onClick = {
                    expanded = false
                    onSelect(service)
                })
            }

        }
    }
}


// ---------------------- ISSUE INPUT ---------------------- //

@Composable
fun IssueInputField(
    maxWords: Int = 100, onTextChange: (String) -> Unit
) {
    var text by remember { mutableStateOf("") }

    val wordCount = text.trim().split("\\s+".toRegex()).filter { it.isNotBlank() }.size

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color(0xFFF7F7F7), RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {

        BasicTextField(
            value = text, onValueChange = {
                if (it.trim().split("\\s+".toRegex()).size <= maxWords) {
                    text = it
                    onTextChange(it)
                }
            }, textStyle = LocalTextStyle.current.copy(
                fontSize = 14.sp, color = Color.Black
            ), modifier = Modifier.fillMaxSize()
        ) { innerTextField ->

            if (text.isEmpty()) {
                Text(
                    text = "Write your issue here...", color = Color(0xFFBFBFBF), fontSize = 14.sp
                )
            }

            innerTextField()
        }

        Text(
            text = stringResource(R.string.word_limit, wordCount, maxWords),
            color = Color(0xFF555555),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
fun TicketCreatedDialog(
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = { onDismiss() }) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x88000000))     // dim background
                .padding(32.dp), contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(24.dp)
                    .width(280.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Green Circle Check Icon
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE8F9F2)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color(0xFF12B97F),
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Title
                Text(
                    text = stringResource(R.string.support_ticket_created), color = Color.Black, fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Subtitle
                Text(
                    text = stringResource(R.string.your_ticket_has_been_successfully_raised_and_we_ll_look_into_it_shortly),
                    color = Color(0xFF777777),
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Optional Close Button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xFF12B97F))
                        .clickable { onDismiss() }
                        .padding(horizontal = 32.dp, vertical = 10.dp)) {
                    Text(
                        text = stringResource(R.string.ok), color = Color.White, fontSize = 15.sp
                    )
                }
            }
        }
    }
}


// ---------------------- OBSERVER ---------------------- //

fun observer(viewModel: GymViewModel, context: Context) {

    viewModel.raiseComplaintResponse.observe(context as RaiseComplaint) { response ->

        showToastC(context, response.message.toString())
        (context as RaiseComplaint).finish()

    }

    viewModel.progress.observe(context as RaiseComplaint) {
        if (it) CustomLoader.showLoader(context) else CustomLoader.hideLoader()
    }
}
