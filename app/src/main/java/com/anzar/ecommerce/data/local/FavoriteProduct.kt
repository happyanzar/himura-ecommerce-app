package com.anzar.ecommerce.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "favorites")
data class FavoriteProduct(@PrimaryKey val id: String, val title: String, val description: String, val price: Double, val imageUrl: String, val uploaderName: String, val uploaderContact: String)
