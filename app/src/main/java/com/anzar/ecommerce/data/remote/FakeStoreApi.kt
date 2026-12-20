package com.anzar.ecommerce.data.remote
import retrofit2.http.GET
data class FakeProduct(val id: Int, val title: String, val price: Double, val description: String, val category: String, val image: String)
interface FakeStoreApi { @GET("products") suspend fun getProducts(): List<FakeProduct> }
