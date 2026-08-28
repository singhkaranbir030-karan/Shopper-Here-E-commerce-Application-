package com.example.shoppers_here.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppers_here.authentication_screens.LoginScreen
import com.example.shoppers_here.authentication_screens.RegisterScreen
import com.example.shoppers_here.ui.screens.*
import com.example.shoppers_here.ui.viewmodel.CartViewModel
import com.example.shoppers_here.ui.viewmodel.ProductViewModel
import com.example.shoppers_here.ui.viewmodel.WishlistViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val cartViewModel: CartViewModel = hiltViewModel()
    val wishlistViewModel: WishlistViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onNext = {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onFinished = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    // Navigate to Login after successful registration
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Home.route) {
            val productViewModel: ProductViewModel = hiltViewModel()
            MainAppScaffold(navController) { innerPadding ->
                HomeScreen(
                    viewModel = productViewModel,
                    onProductClick = { productId ->
                        navController.navigate("product_detail/$productId")
                    },
                    onNotificationClick = {
                        navController.navigate(Screen.Notifications.route)
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productViewModel: ProductViewModel = hiltViewModel()
            val productId = backStackEntry.arguments?.getInt("productId") ?: 1
            ProductDetailScreen(
                productId = productId,
                viewModel = productViewModel,
                cartViewModel = cartViewModel,
                wishlistViewModel = wishlistViewModel,
                onBackClick = { navController.popBackStack() },
                onCheckoutClick = { navController.navigate(Screen.Cart.route) }
            )
        }
        composable(Screen.Search.route) {
            val productViewModel: ProductViewModel = hiltViewModel()
            MainAppScaffold(navController) { innerPadding ->
                SearchScreen(
                    viewModel = productViewModel,
                    onProductClick = { id -> navController.navigate("product_detail/$id") },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(Screen.Wishlist.route) {
            MainAppScaffold(navController) { innerPadding ->
                WishlistScreen(
                    viewModel = wishlistViewModel,
                    onProductClick = { id -> navController.navigate("product_detail/$id") },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(Screen.Cart.route) {
            MainAppScaffold(navController) { innerPadding ->
                CartScreen(
                    viewModel = cartViewModel,
                    wishlistViewModel = wishlistViewModel,
                    onCheckoutClick = { navController.navigate(Screen.Checkout.route) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(Screen.Profile.route) {
            MainAppScaffold(navController) { innerPadding ->
                ProfileScreen(
                    onLogout = { 
                        navController.navigate(Screen.Login.route) { 
                            popUpTo(0) { inclusive = true } 
                        } 
                    },
                    onNavigateToOrders = { navController.navigate(Screen.Orders.route) },
                    onNavigateToWishlist = { navController.navigate(Screen.Wishlist.route) },
                    onNavigateToShippingAddresses = { navController.navigate(Screen.ShippingAddresses.route) },
                    onNavigateToPaymentMethods = { navController.navigate(Screen.PaymentMethods.route) },
                    onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                    onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                    onNavigateToHelpSupport = { navController.navigate(Screen.HelpSupport.route) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(
                cartViewModel = cartViewModel,
                onBackClick = { navController.popBackStack() },
                onOrderPlaced = { 
                    navController.navigate(Screen.OrderSuccess.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                },
                onChangeAddress = { navController.navigate(Screen.ShippingAddresses.route) },
                onChangePayment = { navController.navigate(Screen.PaymentMethods.route) }
            )
        }
        composable(Screen.ShippingAddresses.route) {
            ShippingAddressesScreen(
                viewModel = cartViewModel,
                onBackClick = { navController.popBackStack() },
                onAddAddressClick = { navController.navigate(Screen.AddShippingAddress.route) }
            )
        }
        composable(Screen.AddShippingAddress.route) {
            AddShippingAddressScreen(
                viewModel = cartViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.PaymentMethods.route) {
            PaymentMethodsScreen(
                viewModel = cartViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.OrderSuccess.route) {
            OrderSuccessScreen(onContinueShopping = { 
                navController.navigate(Screen.Home.route) { 
                    popUpTo(Screen.Home.route) { inclusive = true } 
                } 
            })
        }
        composable(Screen.Orders.route) {
            OrdersScreen(
                viewModel = cartViewModel,
                onBackClick = { navController.popBackStack() },
                onOrderClick = { orderId -> navController.navigate("order_details/$orderId") }
            )
        }
        composable(
            route = Screen.OrderDetails.route,
            arguments = listOf(navArgument("orderId") { type = NavType.StringType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
            OrderDetailsScreen(
                orderId = orderId,
                viewModel = cartViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(onBackClick = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBackClick = { navController.popBackStack() })
        }
        composable(Screen.HelpSupport.route) {
            HelpSupportScreen(onBackClick = { navController.popBackStack() })
        }
    }
}

@Composable
fun MainAppScaffold(
    navController: androidx.navigation.NavHostController,
    content: @Composable (androidx.compose.foundation.layout.PaddingValues) -> Unit
) {
    val items = listOf(Screen.Home, Screen.Search, Screen.Wishlist, Screen.Cart, Screen.Profile)
    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon!!, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFDB3022),
                            selectedTextColor = Color(0xFFDB3022),
                            indicatorColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        content(innerPadding)
    }
}
