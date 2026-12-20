package com.anzar.ecommerce.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface FavoriteDao {
 @Query("SELECT * FROM favorites") fun getAll(): Flow<List<FavoriteProduct>>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(product: FavoriteProduct)
 @Delete suspend fun delete(product: FavoriteProduct)
}
