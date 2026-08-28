package com.example.shoppers_here.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.shoppers_here.data.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class WishlistViewModel @Inject constructor() : ViewModel() {
    private val _wishlistItems = MutableStateFlow<List<Product>>(emptyList())
    val wishlistItems: StateFlow<List<Product>> = _wishlistItems.asStateFlow()

    fun toggleWishlist(product: Product) {
        _wishlistItems.update { items ->
            if (items.any { it.id == product.id }) {
                items.filterNot { it.id == product.id }
            } else {
                items + product
            }
        }
    }

    fun isWishlisted(productId: Int): Boolean {
        return _wishlistItems.value.any { it.id == productId }
    }
}
