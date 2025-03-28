package com.example.dicegameapp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(navController: NavController) {
    val gradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF263238),
            Color(0xFF212121),
            Color(0xFF37474F),
            Color(0xFF455A64)
        )
    )
    val buttonGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF1E88E5), // Light blue
            Color(0xFF0D47A1)  // Dark blue
        )
    )
    val button2Gradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF9C27B0), // Purple
            Color(0xFFF06292)  // Light Pink
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Dice Game",
            style = TextStyle(
                fontSize = 42.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(bottom = 60.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            // New Game Button
            Button(
                onClick = { navController.navigate("game") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.White
                ),
                shape = MaterialTheme.shapes.large,
                elevation = ButtonDefaults.buttonElevation(8.dp),
                modifier = Modifier
                    .padding(8.dp)
                    .background(buttonGradient, shape = RoundedCornerShape(20.dp))
            ) {
                Text(text = "New Game", style = TextStyle(fontSize = 20.sp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            // About Button
            Button(
                onClick = { navController.navigate("about") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.White
                ),
                shape = MaterialTheme.shapes.medium,
                elevation = ButtonDefaults.buttonElevation(8.dp),
                modifier = Modifier
                    .padding(8.dp)
                    .background(button2Gradient, shape = RoundedCornerShape(20.dp))
            ) {
                Text(text = "About", style = TextStyle(fontSize = 20.sp))
            }
        }
    }
}
