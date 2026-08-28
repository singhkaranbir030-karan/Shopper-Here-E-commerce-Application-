package com.example.shoppers_here.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpSupportScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Help & Support", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("How can we help you?", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            
            Text("Frequently Asked Questions", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            HelpItem("How to track my order?", "You can track your order in the 'My Orders' section.")
            HelpItem("What is the return policy?", "We offer a 30-day return policy for most items.")
            HelpItem("How to use a promo code?", "Enter your code in the bag section before checkout.")
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Contact Us", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Button(
                onClick = { /* Contact logic */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Chat with Support")
            }
        }
    }
}

@Composable
fun HelpItem(question: String, answer: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = question, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = answer, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
