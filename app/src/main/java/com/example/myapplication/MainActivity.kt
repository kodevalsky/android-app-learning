package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecureTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

// All of the above imports scare me worse than writing c code again

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

// This is preview function, just to make sure i did not fumble while trying to design a semi-nice looking page lol
@Composable
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
fun ExamplePreview() {
    MainScreen()
}

@Composable
fun MainScreen() {
    // Please don't ask me why one variable is remember and other one is rememberTextFieldState, this is so weird
    // since google recommends switching to the second option???? I just did it both ways
    val username = rememberTextFieldState()
    val password = rememberTextFieldState()
    val context = LocalContext.current

    MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            // Aah, love everything in neat columns and rows, reminds of webdev and trying center a div every time
            Column(
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues = innerPadding)
                    .background(MaterialTheme.colorScheme.background)
            ) {
                // This is absolutely cursed, the logo has a different color in the files and a different color in the preview?????
                // Oh and did I forget i spent hours trying to figure out the API to the Material3 icons? smh...
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = stringResource(R.string.app_logo_description),
                    modifier = Modifier
                        .size(200.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                // That's where the meat comes in, when it comes to the color section i just stole it from the docs
                // and it magically worked so I'm not touching it anymore
                TextField(
                    state = username,
                    label = { Text(text = stringResource(R.string.username_input), color = Color.Black) },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.person),
                            contentDescription = stringResource(R.string.person_icon_descritpion), modifier = Modifier.size(30.dp)
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.primary,
                        focusedContainerColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent
                    ),
                    modifier = Modifier.shadow(4.dp, RoundedCornerShape(16.dp))
                )
                // This is also some god-level dark powers magic, why is a regular text with value and onValueChange
                // and this one IS NOT?!?!
                SecureTextField(
                    state = password,
                    label = { Text(text = stringResource(R.string.password_input), color = Color.Black) },
                    // Also I gotta say that I forgot how amazing resources google has for design with Material3...
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.lock),
                            contentDescription = stringResource(R.string.lock_icon_description), modifier = Modifier.size(30.dp)
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.primary,
                        focusedContainerColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent
                    ),
                    modifier = Modifier.shadow(4.dp, RoundedCornerShape(16.dp))
                )
                // This code already cost me a part of my soul, thus I am not touching this button and everyone will have to endure
                // the pain of looking at a bright-colored Login text on BRIGHT COLORED BUTTON
                // I APOLOGIZE
                Button(onClick = {
                    evaluateLogin(username.text.toString(), password.text.toString(), context)
                }) { Text(text = stringResource(R.string.button_description)) }

            }
        }
    }
}

// Luckily all of this looks normal, but code assist tried to gaslight me into writing a function with
// a lambda input and I did not like that, i much prefer this - simpler and a lot more explicit...
fun evaluateLogin(username: String, password: String, context: android.content.Context) {

    val message = if (username == "admin" && password == "password123") {
        "Login Successful"
    } else {
        "Invalid Credentials"
    }
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}