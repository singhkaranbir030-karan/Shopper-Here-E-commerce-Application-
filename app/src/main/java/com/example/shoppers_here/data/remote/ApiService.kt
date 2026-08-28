package com.example.shoppers_here.data.remote

import com.example.shoppers_here.data.model.LoginRequest
import com.example.shoppers_here.data.model.LoginResponse
import com.example.shoppers_here.data.model.Product
import com.example.shoppers_here.data.model.ProductResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("products")
    suspend fun getProducts(): ProductResponse

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    companion object {
        const val BASE_URL = "https://dummyjson.com/"
    }
}
