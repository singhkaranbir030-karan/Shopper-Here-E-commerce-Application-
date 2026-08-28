package com.example.shoppers_here.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String = "", val icon: ImageVector? = null) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Search : Screen("search", "Search", Icons.Default.Search)
    object Wishlist : Screen("wishlist", "Wishlist", Icons.Default.Favorite)
    object Cart : Screen("cart", "Cart", Icons.Default.ShoppingCart)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object ProductDetail : Screen("product_detail/{productId}")
    object Checkout : Screen("checkout")
    object OrderSuccess : Screen("order_success")
    object Orders : Screen("orders")
    object Notifications : Screen("notifications")
    object ShippingAddresses : Screen("shipping_addresses")
    object PaymentMethods : Screen("payment_methods")
    object AddShippingAddress : Screen("add_shipping_address")
    object OrderDetails : Screen("order_details/{orderId}")
    object Settings : Screen("settings")
    object HelpSupport : Screen("help_support")
}
