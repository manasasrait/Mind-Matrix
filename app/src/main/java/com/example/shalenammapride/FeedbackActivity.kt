package com.example.shalenammapride


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import com.google.firebase.database.FirebaseDatabase
import androidx.compose.ui.platform.LocalContext


class FeedbackActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FeedbackScreen()
        }
    }
}

@Composable
fun FeedbackScreen() {
    val context = LocalContext.current

    var feedbackText by remember {
        mutableStateOf("")
    }
    var anonymous by remember {
        mutableStateOf(false)
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Feedback",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = feedbackText,
            onValueChange = {
                feedbackText = it
            },
            label = {
                Text("Enter feedback")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = anonymous,
                onCheckedChange = {
                    anonymous = it
                }
            )

            Text("Submit Anonymously")
        }


        Button(
            onClick = {

                val database = FirebaseDatabase.getInstance()
                val ref = database.getReference("feedback")

                val id = ref.push().key

                val feedbackMap = HashMap<String, String>()
                feedbackMap["message"] = feedbackText
                feedbackMap["time"] = System.currentTimeMillis().toString()
                feedbackMap["name"] =
                    if (anonymous) "Anonymous" else "User"

                if (id != null) {
                    ref.child(id).setValue(feedbackMap)
                }



                Toast.makeText(
                    context,
                    "Feedback Submitted",
                    Toast.LENGTH_SHORT
                ).show()

                feedbackText = ""
            }
        ) {
            Text("Submit")
        }
    }
}