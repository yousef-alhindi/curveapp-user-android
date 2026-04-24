package com.fluper.curve_user_android.ui.recentsearch

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fluper.curve_user_android.R
import com.fluper.curve_user_android.ui.registration.ui.login.CommonBackButton
import com.fluper.curve_user_android.ui.theme.Curve_User_androidTheme


@Preview(showBackground = true)
    @Composable
    fun SearchRestorentScreen(context: Activity,img: Int) {
        MaterialTheme {
            Curve_User_androidTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    RestorentSearchScreen(context,img)
                }
            }


        }

    }

@Composable
fun RestorentSearchScreen(context: Activity,img:Int) {
        Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
            CommonBackButton(
                title = "Location",
                context,
                img,
                R.font.montserrat_semibold,
                R.color.text_black
            )

            Column(modifier = Modifier.padding(15.dp)) {
                SearchBar()
                ColoredDivider()
                CurrentLocationOption()
                RecentSearches()
            }
        }
    }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar() {
    var textState = remember { mutableStateOf(TextFieldValue("")) }

    TextField(
        value = textState.value,
        onValueChange = { textState.value = it },
        leadingIcon = {
            Icon(Icons.Filled.Search, contentDescription = "Search Icon", tint = Color.Gray)
        },
        placeholder = { Text("Search Location") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF0F0F0)),  // Adjust to match your background color exactly
      /*  colors = TextFieldDefaults.textFieldColors(
            containerColor = Color.Transparent,
            cursorColor = Color.Black,
            focusedLeadingIconColor = Color.Gray,
            focusedTextColor = Color.Black,
            unfocusedPlaceholderColor = Color.Gray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent

        )*/

        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            cursorColor = Color.Black,
            focusedLeadingIconColor = Color.Gray,
            focusedTextColor = Color.Black,
            unfocusedPlaceholderColor = Color.Gray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
    ),
    )
}

@Composable
fun CurrentLocationOption() {
    val context = LocalContext.current

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Implement your location logic */ }
            .padding(vertical = 12.dp)
    ) {
        Icon(
            Icons.Filled.LocationOn,
            contentDescription = "Locate Me",
            tint = Color.Gray,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        RecentSearchesHeader( onRowClick = {
           // val intent = Intent(context, CurrentLocationActivity::class.java)
           // context.startActivity(intent)
        })
        //Text("Use my Current Location", color = Color.Black)
    }
}

@Composable
fun RecentSearchesHeader(onRowClick: () -> Unit) {
    Row(
        modifier = Modifier.clickable(onClick = onRowClick)
            .fillMaxWidth()
            .padding(0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Recent Searches",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        TextButton(
            onClick = { /* TODO: Implement the clear action */ },
            modifier = Modifier.align(Alignment.CenterVertically)
        ) {
            Text("Clear")
        }
    }
}

@Composable
fun RecentSearches() {
    Column {
        // Sample list, replace with your actual data and logic
        listOf("XYZ Street, Dubai", "XYZ Street, Dubai", "XYZ Street, Dubai").forEach { location ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 1.dp, vertical = 1.dp)

            ) {
                Text(location, color = Color.Black,modifier = Modifier.weight(1f))
                IconButton(onClick = { /* Handle remove */ }) {
                    Icon(Icons.Filled.Close, contentDescription = "Clear", tint = Color.Black)
                }
            }
        }

    }
}
@Composable
fun ColoredDivider() {
    // Convert hex color to Compose color format
    val lineColor = Color(android.graphics.Color.parseColor("#F6F6F6"))

    Divider(
        color = lineColor,
        thickness = 4.dp,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

