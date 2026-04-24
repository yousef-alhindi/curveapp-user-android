package com.fluper.curve_user_android.ui.registration.ui.login

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.ContentAlpha
import androidx.compose.material.Divider
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fluper.curve_user_android.R
import okhttp3.internal.wait

class TestActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                UserProfileScreen()
            }
        }

    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Preview
    @Composable
    fun UserProfileScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(16.dp)
        ) {
            TopAppBar(
                title = { Text("Complete your Profile") },
                navigationIcon = {
                    Icon(
                        Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.clickable { /* handle back */ })
                },
                /*  backgroundColor = Color.White,
                contentColor = Color.Black,
                elevation = 0.dp*/
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.BottomEnd
            ) {
                CircleImageWithEditIcon()
                Icon(
                    Icons.Filled.Edit, contentDescription = "Edit", modifier = Modifier
                        .size(24.dp)
                        .background(Color.Green, shape = RoundedCornerShape(12.dp))
                        .padding(4.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextFieldWithLabel("Mobile Number", "+964 Enter Mobile Number")
            TextFieldWithLabel("Name", "Renee Sharma")
            val entry1 = Pair("Key1", "Entry1")
            val entry2 = Pair("Key2", "Entry2")
            val entry3 = Pair("Key3", "Entry3")

            SampleSpinner(
                listOf(entry1, entry2, entry3),
                preselected = entry2,
                onSelectionChanged = { selected -> /* do something with selected */ }
            )

            SimpleDropdownTextField()

            TextFieldWithLabel("Gender", "Female")
            TextFieldWithLabel("Birthdate", "17/09/1996")
            TextFieldWithLabel("Height (in cm)", "")
            TextFieldWithLabel("Weight (in kg)", "")

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.green))
            ) {
                Text("Continue", color = Color.White)
            }
        }
    }


    @Composable
    fun SampleSpinner(
        list: List<Pair<String, String>>,
        preselected: Pair<String, String>,
        onSelectionChanged: (selection: Pair<String, String>) -> Unit
    ) {

        var selected by remember { mutableStateOf(preselected) }
        var expanded by remember { mutableStateOf(false) } // initial value

        Box {
            Column {
                TextField(
                    value = (selected.second),
                    onValueChange = { },
                    label = { Text(text = "My List") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = { Icon(Icons.Outlined.ArrowDropDown, null) },
                    readOnly = true
                )
                DropdownMenu(
                    modifier = Modifier.fillMaxWidth(),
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
                                    text = (entry.second),
                                    modifier = Modifier.wrapContentWidth().align(Alignment.Start))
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
                    .clickable(
                        onClick = { expanded = !expanded }
                    )
            )
        }
    }


    @Composable
    fun CircleImageWithEditIcon() {
        Image(
            painter = painterResource(id = R.drawable.user_ic),
            contentDescription = "Profile Image",
            modifier = Modifier
                .size(120.dp)
                .clip(shape = RoundedCornerShape(60.dp)) // Assuming a circular image
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun TextFieldWithLabel(label: String, placeholder: String) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            TextField(
                value = placeholder,
                onValueChange = { /* ReadOnly */ },
                modifier = Modifier.fillMaxWidth(),
                enabled = false,
                colors = TextFieldDefaults.colors(
                    disabledContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.White,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedLabelColor = Color.Black,
                    focusedTrailingIconColor = Color.White,
                    cursorColor = Color.Green
                ),
                keyboardActions = KeyboardActions()
            )
            Divider(color = Color.LightGray, thickness = 1.dp)
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun SimpleDropdownTextField() {
        var expanded by remember { mutableStateOf(false) }
        val options = listOf("Option 1", "Option 2", "Option 3")
        var selectedIndex by remember { mutableStateOf(0) }
        Column(modifier = Modifier.padding(16.dp)) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {
                TextField(
                    value = options[selectedIndex],
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    label = { Text("Choose an option") },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Dropdown icon",
                            Modifier.clickable { expanded = !expanded }
                        )
                    }
                )
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    options.forEachIndexed { index, option ->
                        DropdownMenuItem(onClick = {
                            selectedIndex = index
                            expanded = false
                        },text = { Text(text = option)}, )
                    }
                }
            }
        }

    }

    }









