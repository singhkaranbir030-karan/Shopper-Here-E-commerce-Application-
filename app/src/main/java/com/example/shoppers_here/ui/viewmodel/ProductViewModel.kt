package com.example.shoppers_here.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppers_here.data.model.Product
import com.example.shoppers_here.data.repository.ProductRepository
import com.example.shoppers_here.util.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _products = MutableStateFlow<UIState<List<Product>>>(UIState.Loading)
    val products: StateFlow<UIState<List<Product>>> = _products.asStateFlow()

    private val _productDetail = MutableStateFlow<UIState<Product>>(UIState.Loading)
    val productDetail: StateFlow<UIState<Product>> = _productDetail.asStateFlow()

    // Local products with categories matching UI filter chips exactly
    private val localProducts = listOf(
        // Electronics
        Product(id = 101, title = "iPhone 15 Pro", description = "Latest Apple flagship with A17 Pro chip, titanium design, and advanced camera system with 48MP main sensor.", price = 999.99, discountPercentage = 5.0, rating = 4.8, stock = 50, brand = "Apple", category = "Electronics", image = "https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=400", images = listOf("https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=400")),
        Product(id = 102, title = "Samsung Galaxy S24", description = "Flagship Android phone with Snapdragon 8 Gen 3, 200MP camera, and AI-powered features for everyday use.", price = 899.99, discountPercentage = 8.0, rating = 4.7, stock = 35, brand = "Samsung", category = "Electronics", image = "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=400", images = listOf("https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=400")),
        Product(id = 103, title = "Sony WH-1000XM5", description = "Industry-leading noise cancelling wireless headphones with 30-hour battery life and multipoint connection.", price = 349.99, discountPercentage = 10.0, rating = 4.9, stock = 80, brand = "Sony", category = "Electronics", image = "https://images.unsplash.com/photo-1546435770-a3e426bf472b?w=400", images = listOf("https://images.unsplash.com/photo-1546435770-a3e426bf472b?w=400")),
        Product(id = 104, title = "MacBook Pro 14\"", description = "Supercharged by M3 Pro chip. The most powerful MacBook Pro ever with stunning Liquid Retina XDR display.", price = 1999.99, discountPercentage = 3.0, rating = 4.9, stock = 20, brand = "Apple", category = "Electronics", image = "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400", images = listOf("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400")),
        Product(id = 105, title = "iPad Air 5th Gen", description = "Supercharged by M1 chip. Thin, light and powerful with stunning Liquid Retina display and all-day battery.", price = 749.99, discountPercentage = 6.0, rating = 4.7, stock = 45, brand = "Apple", category = "Electronics", image = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400", images = listOf("https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400")),
        Product(id = 106, title = "Canon EOS R50 Camera", description = "Compact mirrorless camera with 24.2MP CMOS sensor, 4K video recording, and Dual Pixel CMOS AF II.", price = 679.99, discountPercentage = 7.0, rating = 4.6, stock = 25, brand = "Canon", category = "Electronics", image = "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400", images = listOf("https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400")),

        // Jewelery
        Product(id = 201, title = "Diamond Solitaire Ring", description = "Elegant 1-carat diamond solitaire ring in 18K white gold. GIA certified. Perfect for engagements.", price = 2499.99, discountPercentage = 12.0, rating = 4.9, stock = 10, brand = "LuxeGems", category = "Jewelery", image = "https://images.unsplash.com/photo-1605100804763-247f67b3557e?w=400", images = listOf("https://images.unsplash.com/photo-1605100804763-247f67b3557e?w=400")),
        Product(id = 202, title = "Pearl Drop Earrings", description = "Timeless South Sea pearl drop earrings set in 14K gold. A classic statement piece for any occasion.", price = 349.99, discountPercentage = 5.0, rating = 4.8, stock = 30, brand = "PearlCraft", category = "Jewelery", image = "https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?w=400", images = listOf("https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?w=400")),
        Product(id = 203, title = "Gold Rope Chain Necklace", description = "18K solid gold rope chain necklace, 18 inches. Durable and lustrous — perfect for everyday luxury wear.", price = 899.99, discountPercentage = 8.0, rating = 4.7, stock = 20, brand = "GoldForge", category = "Jewelery", image = "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?w=400", images = listOf("https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?w=400")),
        Product(id = 204, title = "Sapphire Tennis Bracelet", description = "Stunning blue sapphire and diamond tennis bracelet in sterling silver. Certified natural sapphires.", price = 1199.99, discountPercentage = 10.0, rating = 4.8, stock = 15, brand = "BlueStar Jewels", category = "Jewelery", image = "https://images.unsplash.com/photo-1611591437281-460bfbe1220a?w=400", images = listOf("https://images.unsplash.com/photo-1611591437281-460bfbe1220a?w=400")),
        Product(id = 205, title = "Rose Gold Bangle Set", description = "Set of 3 stackable rose gold bangles with delicate floral engravings. Perfect gift for loved ones.", price = 199.99, discountPercentage = 15.0, rating = 4.6, stock = 40, brand = "RoseCraft", category = "Jewelery", image = "https://images.unsplash.com/photo-1573408301185-9519f94e1d0f?w=400", images = listOf("https://images.unsplash.com/photo-1573408301185-9519f94e1d0f?w=400")),

        // Men's Clothing
        Product(id = 301, title = "Classic Oxford Shirt", description = "Premium 100% cotton Oxford shirt with button-down collar. A timeless wardrobe essential for every man.", price = 59.99, discountPercentage = 20.0, rating = 4.5, stock = 100, brand = "ClassicWear", category = "Men's Clothing", image = "https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?w=400", images = listOf("https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?w=400")),
        Product(id = 302, title = "Slim Fit Chino Trousers", description = "Modern slim fit chinos in 4-way stretch cotton. Wrinkle-resistant and available in multiple colors.", price = 79.99, discountPercentage = 15.0, rating = 4.4, stock = 75, brand = "UrbanThread", category = "Men's Clothing", image = "https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=400", images = listOf("https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=400")),
        Product(id = 303, title = "Leather Biker Jacket", description = "Genuine full-grain leather biker jacket with asymmetric zip and quilted shoulder panels.", price = 299.99, discountPercentage = 10.0, rating = 4.7, stock = 30, brand = "MotoStyle", category = "Men's Clothing", image = "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400", images = listOf("https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400")),
        Product(id = 304, title = "Italian Wool Suit", description = "Two-piece tailored suit in premium Italian wool. Modern lapels and slim fit silhouette for formal occasions.", price = 499.99, discountPercentage = 12.0, rating = 4.8, stock = 20, brand = "TailorMade", category = "Men's Clothing", image = "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=400", images = listOf("https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=400")),
        Product(id = 305, title = "Graphic Print T-Shirt", description = "100% organic cotton crew-neck tee with original artistic graphic print. Relaxed everyday fit.", price = 29.99, discountPercentage = 25.0, rating = 4.3, stock = 150, brand = "ArtWear", category = "Men's Clothing", image = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=400", images = listOf("https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=400")),

        // Women's Clothing
        Product(id = 401, title = "Floral Wrap Dress", description = "Elegant floral wrap dress in lightweight chiffon with a flattering V-neckline and adjustable tie waist.", price = 89.99, discountPercentage = 18.0, rating = 4.6, stock = 60, brand = "BloomStyle", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1572804013427-4d7ca7268217?w=400", images = listOf("https://images.unsplash.com/photo-1572804013427-4d7ca7268217?w=400")),
        Product(id = 402, title = "High-Waist Skinny Jeans", description = "Premium stretch denim high-waist skinny jeans with sculpting fit and all-day comfort. Mid-blue wash.", price = 69.99, discountPercentage = 20.0, rating = 4.5, stock = 90, brand = "DenimCo", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400", images = listOf("https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400")),
        Product(id = 403, title = "Cashmere Turtleneck", description = "Luxurious 100% Grade-A cashmere turtleneck sweater. Ultra-soft, incredibly warm, and timeless in style.", price = 149.99, discountPercentage = 10.0, rating = 4.8, stock = 40, brand = "LuxeKnit", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=400", images = listOf("https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=400")),
        Product(id = 404, title = "Blazer & Trouser Co-ord", description = "Sharp tailored blazer and matching trouser set in premium fabric. Power dressing made effortlessly elegant.", price = 189.99, discountPercentage = 15.0, rating = 4.7, stock = 35, brand = "PowerSuit", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1594938298603-c8148c4dae35?w=400", images = listOf("https://images.unsplash.com/photo-1594938298603-c8148c4dae35?w=400")),
        Product(id = 405, title = "Boho Maxi Skirt", description = "Bohemian-inspired tiered maxi skirt in breathable cotton. Effortlessly chic from day to evening.", price = 49.99, discountPercentage = 22.0, rating = 4.4, stock = 70, brand = "BohoChic", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?w=400", images = listOf("https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?w=400")),
        Product(id = 406, title = "Linen Shirt Dress", description = "Relaxed linen shirt dress with button front and adjustable belt. Versatile styling from beach to brunch.", price = 79.99, discountPercentage = 12.0, rating = 4.5, stock = 55, brand = "LinenLux", category = "Women's Clothing", image = "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?w=400", images = listOf("https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?w=400"))
    )

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            _products.value = UIState.Loading
            try {
                repository.getProducts()
                    .onSuccess { apiProducts ->
                        // Combine API products + local category products (local ones have unique IDs 101+)
                        val merged = (apiProducts + localProducts).distinctBy { it.id }
                        _products.value = UIState.Success(merged)
                    }
                    .onFailure {
                        // API failed — serve local products so the app works offline too
                        _products.value = UIState.Success(localProducts)
                    }
            } catch (e: Exception) {
                _products.value = UIState.Success(localProducts)
            }
        }
    }

    fun fetchProductDetail(id: Int) {
        viewModelScope.launch {
            _productDetail.value = UIState.Loading
            // Check local products first (they have ids >= 101)
            val localProduct = localProducts.find { it.id == id }
            if (localProduct != null) {
                _productDetail.value = UIState.Success(localProduct)
                return@launch
            }
            repository.getProduct(id)
                .onSuccess { _productDetail.value = UIState.Success(it) }
                .onFailure { _productDetail.value = UIState.Error(it.message ?: "Unknown Error") }
        }
    }
}
