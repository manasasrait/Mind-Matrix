package com.example.shalenammapride
    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.foundation.layout.*
    import androidx.compose.material3.*
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import com.google.firebase.firestore.FirebaseFirestore
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.setValue
    import androidx.compose.material3.Card
    import androidx.compose.material3.CardDefaults

class DailyMealActivity : ComponentActivity() {
    companion object {
        var mealText by mutableStateOf("Loading...")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = FirebaseFirestore.getInstance()

        db.collection("meals")
            .document("Today")
            .get()
            .addOnSuccessListener { document ->

                val breakfast = document.getString("Breakfast")
                val lunch = document.getString("Lunch")
                val dinner = document.getString("Dinner")

                mealText =
                    """
                🍽 Breakfast: $breakfast

                🍛 Lunch: $lunch

                🌙 Dinner: $dinner
                """.trimIndent()
            }

        setContent {
            DailyMealScreen()
        }
    }
}

    @Composable
    fun DailyMealScreen() {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(
                text = "Today's Meal",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Text(
                    text = DailyMealActivity.mealText,
                    modifier = Modifier.padding(20.dp),
                    fontSize = 20.sp
                )
            }
        }
    }
