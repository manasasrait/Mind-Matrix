package com.example.shalenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

class StudentStarsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StudentStarsScreen()
        }
    }
}

@Composable
fun StudentStarsScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Student Stars",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(30.dp))
        Image(
            painter = painterResource(R.drawable.student1),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Top Student - Manasa SR",
            fontSize = 22.sp
        )

        Text(
            text = "AI & ML Department"
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "⭐ Student of the Week",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Manasa SR - AI/ML Top Performer"
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "🏆 Sports Winner"
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "School Cricket Team - District Winners"
                )
            }
        }
    }
}