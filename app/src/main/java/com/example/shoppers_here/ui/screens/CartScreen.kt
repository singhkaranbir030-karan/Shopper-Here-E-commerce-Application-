package com.example.shoppers_here.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.shoppers_here.data.model.CartItem
import com.example.shoppers_here.ui.viewmodel.CartViewModel
import com.example.shoppers_here.ui.viewmodel.PromoCode
import com.example.shoppers_here.ui.viewmodel.WishlistViewModel

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("DefaultLocale")
@Composable
fun CartScreen(
    viewModel: CartViewModel,
    wishlistViewModel: WishlistViewModel,
    onCheckoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val appliedPromo by viewModel.appliedPromoCode.collectAsState()
    val totalAmount by viewModel.totalAmount.collectAsState()
    
    var promoCodeText by remember { mutableStateOf("") }
    var showPromoSheet by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    IconButton(onClick = { /* Search */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text(
                text = "My Bag",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (cartItems.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.ShoppingBag, null, modifier = Modifier.size(64.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Your bag is empty", color = Color.Gray)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    items(cartItems) { item ->
                        CartItemCard(
                            item = item,
                            onIncrease = { viewModel.updateQuantity(item.product.id, item.quantity + 1) },
                            onDecrease = { viewModel.updateQuantity(item.product.id, item.quantity - 1) },
                            onRemove = { viewModel.removeFromCart(item.product.id) },
                            onFavorite = { wishlistViewModel.toggleWishlist(item.product) }
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                        // Promo Code Input
                        OutlinedTextField(
                            value = appliedPromo?.code ?: promoCodeText,
                            onValueChange = { promoCodeText = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Enter your promo code") },
                            shape = RoundedCornerShape(8.dp),
                            trailingIcon = {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color.Black)
                                        .clickable { showPromoSheet = true },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.ArrowForward, null, tint = Color.White, modifier = Modifier.size(20.dp))
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.LightGray,
                                unfocusedBorderColor = Color.Transparent,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Total amount:", color = Color.Gray, fontSize = 14.sp)
                            Text(
                                text = "${String.format("%.0f", totalAmount)}$",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = onCheckoutClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
                            shape = RoundedCornerShape(25.dp)
                        ) {
                            Text("CHECK OUT", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    if (showPromoSheet) {
        ModalBottomSheet(
            onDismissRequest = { showPromoSheet = false },
            sheetState = sheetState
        ) {
            PromoBottomSheetContent(
                onApply = { promo ->
                    viewModel.applyPromoCode(promo)
                    showPromoSheet = false
                }
            )
        }
    }
}

@Composable
fun CartItemCard(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
    onFavorite: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().height(104.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = item.product.image,
                contentDescription = null,
                modifier = Modifier.width(104.dp).fillMaxHeight(),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = item.product.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Box {
                        IconButton(onClick = { showMenu = true }, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.MoreVert, null, tint = Color.Gray)
                        }
                        DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                            DropdownMenuItem(
                                text = { Text("Add to favorites") },
                                onClick = { onFavorite(); showMenu = false }
                            )
                            DropdownMenuItem(
                                text = { Text("Delete from the list") },
                                onClick = { onRemove(); showMenu = false }
                            )
                        }
                    }
                }
                Text("Color: Black  Size: L", color = Color.Gray, fontSize = 11.sp)
                Spacer(modifier = Modifier.weight(1f))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            onClick = onDecrease,
                            modifier = Modifier.size(36.dp),
                            shape = CircleShape,
                            shadowElevation = 2.dp,
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Remove, null, modifier = Modifier.size(20.dp), tint = Color.Gray)
                            }
                        }
                        Text("${item.quantity}", modifier = Modifier.padding(horizontal = 16.dp), fontWeight = FontWeight.Medium)
                        Surface(
                            onClick = onIncrease,
                            modifier = Modifier.size(36.dp),
                            shape = CircleShape,
                            shadowElevation = 2.dp,
                            color = Color.White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Add, null, modifier = Modifier.size(20.dp), tint = Color.Gray)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text("${String.format("%.0f", item.product.price * item.quantity)}$", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PromoBottomSheetContent(onApply: (PromoCode) -> Unit) {
    val promoCodes = listOf(
        PromoCode("mypromocode2020", 10, "Personal offer", 6),
        PromoCode("summer2020", 15, "Summer Sale", 23),
        PromoCode("personal22", 22, "Personal offer", 6)
    )

    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
        Text("Your Promo Codes", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))
        promoCodes.forEach { promo ->
            PromoCodeItem(promo, onApply)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PromoCodeItem(promo: PromoCode, onApply: (PromoCode) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(80.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier.fillMaxHeight().width(80.dp).background(Color(0xFFDB3022)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${promo.discountPercent}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                    Text("% off", color = Color.White, fontSize = 12.sp)
                }
            }
            Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                Text(promo.description, fontWeight = FontWeight.Bold)
                Text(promo.code, fontSize = 11.sp)
            }
            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.End) {
                Text("${promo.daysRemaining} days remaining", color = Color.Gray, fontSize = 11.sp)
                Button(
                    onClick = { onApply(promo) },
                    modifier = Modifier.height(32.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp)
                ) {
                    Text("Apply", fontSize = 12.sp)
                }
            }
        }
    }
}
