package com.anzar.ecommerce.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.data.local.FavoriteProduct
import com.anzar.ecommerce.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel class ProductViewModel @Inject constructor(private val repo: ProductRepository) : ViewModel() {
 val products = MutableStateFlow<List<Product>>(emptyList())
 val recommended = MutableStateFlow<List<Product>>(emptyList())
 val favorites: StateFlow<List<FavoriteProduct>> =
   repo.favorites().catch { emit(emptyList()) }
     .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
 init { load() }
 fun load() = viewModelScope.launch {
   try { products.value = repo.getProducts() } catch (t: Throwable) { /* keep current list */ }
   try { recommended.value = repo.getRecommended() } catch (t: Throwable) { recommended.value = emptyList() }
 }
 fun upload(product: Product) = viewModelScope.launch {
   try { repo.uploadProduct(product) } catch (t: Throwable) { }
   load()
 }
 fun addFavorite(product: Product) = viewModelScope.launch { try { repo.addFavorite(product) } catch (t: Throwable) { } }
 fun removeFavorite(product: FavoriteProduct) = viewModelScope.launch { try { repo.removeFavorite(product) } catch (t: Throwable) { } }
}
