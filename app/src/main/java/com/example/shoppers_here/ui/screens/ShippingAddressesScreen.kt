package com.example.shoppers_here.ui.screens

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppers_here.ui.viewmodel.CartViewModel
import com.example.shoppers_here.ui.viewmodel.ShippingAddress

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShippingAddressesScreen(
    viewModel: CartViewModel,
    onBackClick: () -> Unit,
    onAddAddressClick: () -> Unit
) {
    val addresses by viewModel.shippingAddresses.collectAsState()
    val selectedAddress by viewModel.selectedAddress.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Shipping Addresses", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddAddressClick,
                containerColor = Color.Black,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Address")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(addresses) { address ->
                AddressCard(
                    address = address,
                    isSelected = selectedAddress?.id == address.id,
                    onSelect = { viewModel.selectAddress(address) }
                )
            }
        }
    }
}

@Composable
fun AddressCard(
    address: ShippingAddress,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(address.fullName, fontWeight = FontWeight.Medium)
                Text(
                    "Edit",
                    color = Color(0xFFDB3022),
                    modifier = Modifier.clickable { /* Edit logic */ }
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "${address.address}\n${address.city}, ${address.state} ${address.zipCode}, ${address.country}",
                color = Color.Black,
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isSelected,
                    onCheckedChange = { if (it) onSelect() },
                    colors = CheckboxDefaults.colors(checkedColor = Color.Black)
                )
                Text("Use as the shipping address", fontSize = 14.sp)
            }
        }
    }
}
