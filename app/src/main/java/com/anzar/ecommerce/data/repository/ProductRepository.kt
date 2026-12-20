package com.anzar.ecommerce.data.repository
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.data.local.*
import com.anzar.ecommerce.data.remote.FakeStoreApi
import com.anzar.ecommerce.di.FirebaseServices
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
class ProductRepository @Inject constructor(
    private val firebase: FirebaseServices,
    private val favoriteDao: FavoriteDao,
    private val api: FakeStoreApi
) {
    // Products uploaded in offline demo mode (no Firestore), shown in feed.
    private val localUploads = mutableListOf<Product>()
 suspend fun getProducts(): List<Product> {
   val firestore = firebase.firestore
   if (firestore == null) return localUploads + sampleProducts()
   return try {
     val list = firestore.collection("products").get().await().documents
         .mapNotNull { it.toObject(Product::class.java)?.copy(id = it.id) }
     if (list.isEmpty()) localUploads + sampleProducts() else localUploads + list
   } catch (t: Throwable) { localUploads + sampleProducts() }
 }
 suspend fun uploadProduct(product: Product) {
   val toSave = if (product.id.isBlank())
       product.copy(id = "local-" + System.currentTimeMillis()) else product
   val firestore = firebase.firestore
   if (firestore == null) { localUploads.add(0, toSave); return }
   try { firestore.collection("products").add(toSave).await() }
   catch (t: Throwable) { localUploads.add(0, toSave) }
 }
 suspend fun getRecommended(): List<Product> = try { api.getProducts().map { Product(it.id.toString(), it.title, it.description, it.price * 83, it.price * 83 * 1.6, 4.2, listOf(it.image), "FakeStore", "support@fakestoreapi.com", it.category) } } catch (t: Throwable) { emptyList() }
 fun favorites(): Flow<List<FavoriteProduct>> = favoriteDao.getAll()
 suspend fun addFavorite(product: Product) = favoriteDao.insert(FavoriteProduct(product.id, product.title, product.description, product.price, product.imageUrls.firstOrNull() ?: "", product.uploaderName, product.uploaderContact))
 suspend fun removeFavorite(product: FavoriteProduct) = favoriteDao.delete(product)
 private fun sampleProducts() = listOf(
  Product("1","boAt Rockerz 450 Bluetooth Headphones","40mm drivers, 15 hours playback, padded ear cushions",1299.0,3990.0,4.3,listOf("file:///android_asset/products/product1_headphones.jpg"),"Anzar","anzar@example.com","Electronics"),
  Product("2","Nike Revolution Running Shoes","Lightweight mesh shoes for daily running and gym",2995.0,4995.0,4.4,listOf("file:///android_asset/products/product2_shoes.jpg"),"Sara Khan","sara@example.com","Fashion"),
  Product("3","Noise ColorFit Pro Smartwatch","AMOLED display, SpO2, heart rate and sleep tracking",3499.0,7999.0,4.2,listOf("file:///android_asset/products/product3_smartwatch.jpg"),"Rahul Verma","rahul@example.com","Electronics"),
  Product("4","Men Cotton Casual Shirt","Regular fit, breathable cotton, perfect for daily wear",799.0,1999.0,4.1,listOf("file:///android_asset/products/product4_shirt.jpg"),"Priya Singh","priya@example.com","Fashion"),
  Product("5","Milton Thermosteel Bottle 1L","Keeps water cold 24 hours, leak proof steel bottle",649.0,1295.0,4.5,listOf("file:///android_asset/products/product5_bottle.jpg"),"Anzar","anzar@example.com","Home"),
  Product("6","JBL Flip Portable Speaker","Deep bass, IPX7 waterproof, 12 hours playtime",7499.0,11999.0,4.6,listOf("file:///android_asset/products/product6_speaker.jpg"),"TechStore India","support@techstore.in","Electronics"),
  Product("7","Women Handbag Shoulder Bag","Spacious handbag with zip closure and sling strap",1099.0,2999.0,4.2,listOf("file:///android_asset/products/product7_handbag.jpg"),"Sara Khan","sara@example.com","Fashion"),
  Product("8","Philips Air Fryer 4.1L","Rapid air technology, 90% less fat, digital panel",5995.0,9995.0,4.4,listOf("file:///android_asset/products/product8_airfryer.jpg"),"HomeKart","care@homekart.in","Home"),
  Product("9","HP Wireless Mouse","2.4GHz wireless, 1600 DPI, long battery life",599.0,1499.0,4.3,listOf("file:///android_asset/products/product9_mouse.jpg"),"TechStore India","support@techstore.in","Electronics"),
  Product("10","Cotton Bedsheet Double Size","144 TC cotton bedsheet with 2 pillow covers",899.0,2199.0,4.0,listOf("file:///android_asset/products/product10_bedsheet.jpg"),"HomeKart","care@homekart.in","Home")
 )}