package com.example.shoppers_here.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppers_here.data.model.CartItem
import com.example.shoppers_here.data.model.Order
import com.example.shoppers_here.data.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class ShippingAddress(
    val id: String,
    val fullName: String,
    val address: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val country: String,
    val isDefault: Boolean = false
)

data class PaymentCard(
    val id: String,
    val cardNumber: String,
    val cardHolderName: String,
    val expiryDate: String,
    val cvv: String,
    val type: String, // "Mastercard", "Visa"
    val isDefault: Boolean = false
)

data class PromoCode(
    val code: String,
    val discountPercent: Int,
    val description: String,
    val daysRemaining: Int
)

@HiltViewModel
class CartViewModel @Inject constructor() : ViewModel() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _selectedAddress = MutableStateFlow<ShippingAddress?>(null)
    val selectedAddress = _selectedAddress.asStateFlow()

    private val _selectedPaymentCard = MutableStateFlow<PaymentCard?>(null)
    val selectedPaymentCard = _selectedPaymentCard.asStateFlow()

    private val _appliedPromoCode = MutableStateFlow<PromoCode?>(null)
    val appliedPromoCode = _appliedPromoCode.asStateFlow()

    private val _shippingAddresses = MutableStateFlow<List<ShippingAddress>>(listOf(
        ShippingAddress("1", "Jane Doe", "3 Newbridge Court", "Chino Hills", "CA", "91709", "United States", true)
    ))
    val shippingAddresses = _shippingAddresses.asStateFlow()

    private val _paymentCards = MutableStateFlow<List<PaymentCard>>(listOf(
        PaymentCard("1", "**** **** **** 3947", "Jennyfer Doe", "05/23", "567", "Mastercard", true)
    ))
    val paymentCards = _paymentCards.asStateFlow()

    private val _placedOrders = MutableStateFlow<List<Order>>(emptyList())
    val placedOrders = _placedOrders.asStateFlow()

    // Fully reactive calculated properties
    val subtotal: StateFlow<Double> = _cartItems.map { items ->
        items.sumOf { it.product.price * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    val discountAmount: StateFlow<Double> = combine(_cartItems, _appliedPromoCode) { items, promo ->
        if (promo == null) 0.0 
        else items.sumOf { it.product.price * it.quantity } * (promo.discountPercent / 100.0)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    val totalAmount: StateFlow<Double> = combine(subtotal, discountAmount) { sub, disc ->
        sub - disc
    }.stateIn(viewModelScope, SharingStarted.Eagerly, 0.0)

    init {
        _selectedAddress.value = _shippingAddresses.value.find { it.isDefault }
        _selectedPaymentCard.value = _paymentCards.value.find { it.isDefault }
    }

    fun addToCart(product: Product) {
        _cartItems.update { items ->
            val existingItem = items.find { it.product.id == product.id }
            if (existingItem != null) {
                items.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                items + CartItem(product)
            }
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.update { items ->
            items.filterNot { it.product.id == productId }
        }
    }

    fun updateQuantity(productId: Int, quantity: Int) {
        if (quantity <= 0) {
            removeFromCart(productId)
            return
        }
        _cartItems.update { items ->
            items.map {
                if (it.product.id == productId) it.copy(quantity = quantity) else it
            }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        _appliedPromoCode.value = null
    }

    fun applyPromoCode(promo: PromoCode?) {
        _appliedPromoCode.value = promo
    }

    fun selectAddress(address: ShippingAddress) {
        _selectedAddress.value = address
    }

    fun addAddress(address: ShippingAddress) {
        _shippingAddresses.update { it + address }
        if (address.isDefault || _selectedAddress.value == null) {
            _selectedAddress.value = address
        }
    }

    fun selectPaymentCard(card: PaymentCard) {
        _selectedPaymentCard.value = card
    }

    fun addPaymentCard(card: PaymentCard) {
        _paymentCards.update { it + card }
        if (card.isDefault || _selectedPaymentCard.value == null) {
            _selectedPaymentCard.value = card
        }
    }

    fun placeOrder() {
        val items = _cartItems.value
        if (items.isEmpty()) return
        
        val newOrder = Order(
            id = "ORD-${System.currentTimeMillis() % 10000}",
            date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()),
            totalAmount = totalAmount.value + 15.0, // Total after discount + Delivery
            status = "Processing",
            items = items
        )
        _placedOrders.update { it + newOrder }
        clearCart()
    }
}
