package com.anzar.ecommerce.data
data class Product(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val mrp: Double = 0.0,
    val rating: Double = 4.2,
    val imageUrls: List<String> = emptyList(),
    val uploaderName: String = "",
    val uploaderContact: String = "",
    val category: String = "General"
)
