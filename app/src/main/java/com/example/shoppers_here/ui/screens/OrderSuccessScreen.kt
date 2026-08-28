package com.example.shoppers_here.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppers_here.R

@Composable
fun OrderSuccessScreen(
    onContinueShopping: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Using a Box to represent the illustration from Figma if images aren't available
            // In a real project, you'd use a specific Painter or Lottie animation
            Box(
                modifier = Modifier
                    .size(250.dp)
                    .padding(bottom = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder for the "Success" illustration
                Text("🎉", fontSize = 120.sp) 
            }

            Text(
                text = "Success!",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Your order will be delivered soon.\nThank you for choosing our app!",
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 32.dp),
                lineHeight = 22.sp
            )
        }

        // Bottom Button
        Button(
            onClick = onContinueShopping,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
                .padding(bottom = 32.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("CONTINUE SHOPPING", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
