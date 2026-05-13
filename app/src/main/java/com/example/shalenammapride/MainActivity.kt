package com.example.shalenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.shalenammapride.ui.theme.ShaleNammaPrideTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Intent
import com.google.firebase.FirebaseApp
import androidx.compose.foundation.background
import androidx.compose.runtime.*
import androidx.compose.material3.Switch
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        FirebaseApp.initializeApp(this)

        setContent {

            ShaleNammaPrideTheme {

                var isKannada by remember { mutableStateOf(false) }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFEAF6FF)),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = if (isKannada) "ಕನ್ನಡ" else "English"
                        )

                        Switch(
                            checked = isKannada,
                            onCheckedChange = {
                                isKannada = it
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = null
                    )

                    Text(
                        text =
                            if (isKannada)
                                "ಶಾಲೆ ನಮ್ಮ ಹೆಮ್ಮೆ"
                            else
                                "ShaleNammaPride",

                        fontSize = 30.sp
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    Button(
                        onClick = {

                            val intent = Intent(
                                this@MainActivity,
                                DailyMealActivity::class.java
                            )

                            startActivity(intent)
                        },
                        modifier = Modifier
                            .width(220.dp)
                            .height(60.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF9800)
                        )

                    ) {

                        Text(
                            text =
                                if (isKannada)
                                    "ದಿನದ ಊಟ"
                                else
                                    "Daily Meal"
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {

                            val intent = Intent(
                                this@MainActivity,
                                FacilityTourActivity::class.java
                            )

                            startActivity(intent)
                        },
                        modifier = Modifier
                            .width(220.dp)
                            .height(60.dp),
                    ) {

                        Text(
                            text =
                                if (isKannada)
                                    "ಸೌಲಭ್ಯ ಪ್ರವಾಸ"
                                else
                                    "Facility Tour"
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {

                            val intent = Intent(
                                this@MainActivity,
                                StudentStarsActivity::class.java
                            )

                            startActivity(intent)
                        },
                        modifier = Modifier
                            .width(220.dp)
                            .height(60.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF7B1FA2)
                        )
                    ) {

                        Text(
                            text =
                                if (isKannada)
                                    "ವಿದ್ಯಾರ್ಥಿ ನಕ್ಷತ್ರಗಳು"
                                else
                                    "Student Stars"
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {

                            val intent = Intent(
                                this@MainActivity,
                                FeedbackActivity::class.java
                            )

                            startActivity(intent)
                        },
                        modifier = Modifier
                            .width(220.dp)
                            .height(60.dp),
                                colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2E7D32)
                                )

                    ) {

                        Text(
                            text =
                                if (isKannada)
                                    "ಅಭಿಪ್ರಾಯ"
                                else
                                    "Feedback"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShaleNammaPrideTheme {
        Greeting("Android")
    }
}