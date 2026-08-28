
package com.example.shoppers_here.data.repository

import com.example.shoppers_here.data.model.LoginRequest
import com.example.shoppers_here.data.model.LoginResponse
import com.example.shoppers_here.data.model.Product
import com.example.shoppers_here.data.remote.ApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val apiService: ApiService
) {

    suspend fun getProducts(): Result<List<Product>> {

        return try {

            val response = apiService.getProducts()

            Result.success(response.products)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun getProduct(id: Int): Result<Product> {

        return try {

            val response = apiService.getProduct(id)

            Result.success(response)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun login(request: LoginRequest): Result<LoginResponse> {

        return try {

            val response = apiService.login(request)

            Result.success(response)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}
