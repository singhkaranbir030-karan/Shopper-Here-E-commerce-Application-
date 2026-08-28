package com.example.shoppers_here.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppers_here.ui.viewmodel.CartViewModel

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    cartViewModel: CartViewModel,
    onBackClick: () -> Unit,
    onOrderPlaced: () -> Unit,
    onChangeAddress: () -> Unit,
    onChangePayment: () -> Unit
) {
    val selectedAddress by cartViewModel.selectedAddress.collectAsState()
    val selectedPayment by cartViewModel.selectedPaymentCard.collectAsState()
    val subtotal by cartViewModel.subtotal.collectAsState()
    val discount by cartViewModel.discountAmount.collectAsState()
    
    var selectedDeliveryMethod by remember { mutableStateOf("FedEx") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Checkout", fontWeight = FontWeight.Bold) },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Shipping Address Section
            Text("Shipping address", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(selectedAddress?.fullName ?: "Add Name", fontWeight = FontWeight.Medium)
                        Text(
                            "Change",
                            color = Color(0xFFDB3022),
                            modifier = Modifier.clickable { onChangeAddress() }
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "${selectedAddress?.address ?: ""}\n${selectedAddress?.city ?: ""}, ${selectedAddress?.state ?: ""} ${selectedAddress?.zipCode ?: ""}, ${selectedAddress?.country ?: ""}",
                        color = Color.Black,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Payment Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Payment", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Change",
                    color = Color(0xFFDB3022),
                    modifier = Modifier.clickable { onChangePayment() }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Card(
                    modifier = Modifier.size(64.dp, 38.dp),
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Text(selectedPayment?.type ?: "CARD", fontWeight = FontWeight.Bold, fontSize = 10.sp)
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(selectedPayment?.cardNumber ?: "**** **** **** ****", fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Delivery Method Section
            Text("Delivery method", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DeliveryMethodCard(
                    name = "FedEx",
                    time = "2-3 days",
                    isSelected = selectedDeliveryMethod == "FedEx",
                    onClick = { selectedDeliveryMethod = "FedEx" }
                )
                DeliveryMethodCard(
                    name = "USPS",
                    time = "2-3 days",
                    isSelected = selectedDeliveryMethod == "USPS",
                    onClick = { selectedDeliveryMethod = "USPS" }
                )
                DeliveryMethodCard(
                    name = "DHL",
                    time = "2-3 days",
                    isSelected = selectedDeliveryMethod == "DHL",
                    onClick = { selectedDeliveryMethod = "DHL" }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Summary Section
            val deliveryCost = 15.0
            val summaryTotal = (subtotal - discount) + deliveryCost

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Order:", color = Color.Gray)
                    Text("${String.format("%.0f", subtotal)}$", fontWeight = FontWeight.Bold)
                }
                if (discount > 0) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Discount:", color = Color.Gray)
                        Text("-${String.format("%.0f", discount)}$", fontWeight = FontWeight.Bold, color = Color(0xFFDB3022))
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Delivery:", color = Color.Gray)
                    Text("${String.format("%.0f", deliveryCost)}$", fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Summary:", color = Color.Gray, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("${String.format("%.0f", summaryTotal)}$", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    cartViewModel.placeOrder()
                    onOrderPlaced()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
                shape = RoundedCornerShape(25.dp),
                enabled = selectedAddress != null && selectedPayment != null
            ) {
                Text("SUBMIT ORDER", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DeliveryMethodCard(
    name: String,
    time: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(100.dp)
            .height(72.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 2.dp),
        border = if (isSelected) BorderStroke(1.dp, Color(0xFFDB3022)) else null
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(time, color = Color.Gray, fontSize = 11.sp)
        }
    }
}
