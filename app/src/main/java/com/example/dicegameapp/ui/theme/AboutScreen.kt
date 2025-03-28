package com.example.dicegameapp.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

@Composable
fun AboutScreen(navController: NavController) {
    AlertDialog(
        onDismissRequest = { navController.popBackStack() },
        title = {
            Text(
                text = "About",
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(
                text = "Student ID: W2052950\nName: Chamidu Lakshan\n\n" +
                        "I confirm that I understand what plagiarism is and have read and " +
                        "understood the section on Assessment Offences in the Essential Information for Students. " +
                        "The work that I have submitted is entirely my own. Any work from other authors is duly referenced and acknowledged.",
                color = Color(0xFFFFFFFF),
                textAlign = TextAlign.Justify
            )
        },
        confirmButton = {
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50), // Custom button background color (green)
                    contentColor = Color.White // Button text color (white)
                )
            ) {
                Text("OK")
            }
        },

        containerColor = Color(0xFF121212),
    )
}
