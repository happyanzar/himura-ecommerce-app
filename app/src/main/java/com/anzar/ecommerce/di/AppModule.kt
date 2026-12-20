package com.anzar.ecommerce.di
import android.content.Context
import androidx.room.Room
import com.anzar.ecommerce.data.local.*
import com.anzar.ecommerce.data.remote.FakeStoreApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

// NOTE: FirebaseAuth/Firestore are intentionally NOT provided here.
// Providing them eagerly called getInstance() during Hilt injection at
// launch, which crashed without google-services.json. Use the guarded,
// lazy FirebaseServices wrapper instead.
@Module @InstallIn(SingletonComponent::class)
object AppModule {
 @Provides @Singleton fun provideDatabase(@ApplicationContext context: Context) =
    Room.databaseBuilder(context, AppDatabase::class.java, "ecommerce.db")
        .fallbackToDestructiveMigration().build()
 @Provides fun provideFavoriteDao(db: AppDatabase) = db.favoriteDao()
 @Provides @Singleton fun provideApi(): FakeStoreApi = Retrofit.Builder()
    .baseUrl("https://fakestoreapi.com/")
    .addConverterFactory(GsonConverterFactory.create()).build()
    .create(FakeStoreApi::class.java)
}
