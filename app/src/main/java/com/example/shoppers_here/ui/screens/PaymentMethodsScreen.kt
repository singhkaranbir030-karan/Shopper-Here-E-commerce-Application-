package com.example.shoppers_here.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppers_here.ui.viewmodel.CartViewModel
import com.example.shoppers_here.ui.viewmodel.PaymentCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentMethodsScreen(
    viewModel: CartViewModel,
    onBackClick: () -> Unit
) {
    val cards by viewModel.paymentCards.collectAsState()
    val selectedCard by viewModel.selectedPaymentCard.collectAsState()
    var showAddCardSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Payment methods", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddCardSheet = true },
                containerColor = Color.Black,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Card")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Your payment cards", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(24.dp))
            
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(cards) { card ->
                    PaymentCardItem(
                        card = card,
                        isSelected = selectedCard?.id == card.id,
                        onSelect = { viewModel.selectPaymentCard(card) }
                    )
                }
            }
        }
    }

    if (showAddCardSheet) {
        ModalBottomSheet(onDismissRequest = { showAddCardSheet = false }) {
            AddCardSheetContent(onAdd = { card ->
                viewModel.addPaymentCard(card)
                showAddCardSheet = false
            })
        }
    }
}

@Composable
fun PaymentCardItem(
    card: PaymentCard,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(216.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (card.type == "Mastercard") Color(0xFF222222) else Color(0xFF9B9B9B)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp)) {
                // Card Chip - simplified
                Box(
                    modifier = Modifier
                        .size(32.dp, 24.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFFFFD700).copy(alpha = 0.8f))
                )
                
                Text(
                    text = card.cardNumber,
                    color = Color.White,
                    fontSize = 24.sp,
                    letterSpacing = 2.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text("Card Holder Name", color = Color.White.copy(alpha = 0.6f), fontSize = 10.sp)
                        Text(card.cardHolderName, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Column {
                        Text("Expiry Date", color = Color.White.copy(alpha = 0.6f), fontSize = 10.sp)
                        Text(card.expiryDate, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    // Logo placeholder
                    Text(card.type, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isSelected,
                onCheckedChange = { if (it) onSelect() },
                colors = CheckboxDefaults.colors(checkedColor = Color.Black)
            )
            Text("Use as default payment method", fontSize = 14.sp)
        }
    }
}

@Composable
fun AddCardSheetContent(onAdd: (PaymentCard) -> Unit) {
    var name by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var isDefault by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp).navigationBarsPadding()) {
        Text("Add new card", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(24.dp))
        
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name on card") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = number, onValueChange = { number = it }, label = { Text("Card number") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            OutlinedTextField(value = expiry, onValueChange = { expiry = it }, label = { Text("Expire Date") }, modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            OutlinedTextField(value = cvv, onValueChange = { cvv = it }, label = { Text("CVV") }, modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = isDefault, onCheckedChange = { isDefault = it }, colors = CheckboxDefaults.colors(checkedColor = Color.Black))
            Text("Set as default payment method")
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                onAdd(PaymentCard(java.util.UUID.randomUUID().toString(), number, name, expiry, cvv, "Visa", isDefault))
            },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("ADD CARD")
        }
    }
}
