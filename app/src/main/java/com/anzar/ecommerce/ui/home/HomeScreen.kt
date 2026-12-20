package com.anzar.ecommerce.ui.home
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.ui.*
import com.anzar.ecommerce.viewmodel.ProductViewModel

@Composable fun RatingBadge(rating: Double) {
    Row(Modifier.background(HimuraGreen, RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(rating.toString(), color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Icon(Icons.Filled.Star, null, tint = Color.White, modifier = Modifier.size(12.dp))
    }
}

@Composable fun ProductCard(product: Product, onFavorite: () -> Unit, onClick: () -> Unit) {
    val discount = if (product.mrp > product.price) ((product.mrp - product.price) / product.mrp * 100).toInt() else 0
    Card(Modifier.padding(5.dp).clickable { onClick() }, shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(3.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Box {
            ProductImage(product.imageUrls.firstOrNull(), product.title, Modifier.fillMaxWidth().height(150.dp), contentScale = ContentScale.Crop)
            IconButton(onClick = onFavorite, modifier = Modifier.align(Alignment.TopEnd)) {
                Icon(Icons.Filled.Favorite, "Add to favorites", tint = Color(0xFFC2C2C2))
            }
            if (discount > 0) Text("$discount% OFF", Modifier.align(Alignment.TopStart).background(HimuraGreen).padding(horizontal = 6.dp, vertical = 2.dp), color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.padding(10.dp)) {
            Text(product.title, maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 14.sp)
            Spacer(Modifier.height(5.dp)); RatingBadge(product.rating)
            Spacer(Modifier.height(5.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(formatPrice(product.price), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                if (product.mrp > 0) { Spacer(Modifier.width(6.dp)); Text(formatPrice(product.mrp), color = Color.Gray, fontSize = 12.sp, textDecoration = TextDecoration.LineThrough) }
            }
            Text("Free delivery", color = HimuraGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable fun HomeScreen(viewModel: ProductViewModel, onProduct: (Product) -> Unit) {
    val products by viewModel.products.collectAsState()
    val recommended by viewModel.recommended.collectAsState()
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("All") }
    val categories = listOf("All", "Electronics", "Fashion", "Home")
    val filtered = products.filter { (category == "All" || it.category == category) && it.title.contains(search, true) }
    Column(Modifier.fillMaxSize().background(HimuraBg)) {
        Column(Modifier.background(HimuraGradient).padding(horizontal = 16.dp, vertical = 14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                HimuraLogo(40.dp)
                Spacer(Modifier.weight(1f))
                Box {
                    Icon(Icons.Filled.ShoppingCart, "Cart", tint = Color.White, modifier = Modifier.size(28.dp))
                    Text("2", color = HimuraDeepNavy, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.align(Alignment.TopEnd).background(HimuraGold, RoundedCornerShape(50)).padding(horizontal = 5.dp, vertical = 1.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("Deliver to Anzar - Mira Road East 401107", color = Color(0xFFBDBDBD), fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(search, { search = it }, placeholder = { Text("Search Himura for products & brands") },
                leadingIcon = { Icon(Icons.Filled.Search, null, tint = HimuraNavy) },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White))
        }
        val categoryImages = mapOf(
            "All" to "file:///android_asset/products/category_all.jpg",
            "Electronics" to "file:///android_asset/products/category_electronics.jpg",
            "Fashion" to "file:///android_asset/products/category_fashion.jpg",
            "Home" to "file:///android_asset/products/category_home.jpg"
        )
        LazyRow(Modifier.background(Color.White).padding(10.dp), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            items(categories) { cat ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { category = cat }) {
                    ProductImage(categoryImages[cat], cat, Modifier.size(60.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                    Text(cat, fontSize = 12.sp, fontWeight = if (category == cat) FontWeight.Bold else FontWeight.Normal, color = if (category == cat) HimuraNavy else Color.Black)
                }
            }
        }
        val banners = listOf(
            Triple("THE EDIT", "Up to 70% off electronics", Color(0xFF111111)),
            Triple("NEW SEASON", "Min. 50% off top brands", Color(0xFF262626)),
            Triple("HOME COLLECTION", "Essentials from \u20B9599", Color(0xFFF2F2F2))
        )
        LazyRow(Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(banners) { (title, subtitle, bg) ->
                Box(Modifier.width(300.dp).background(bg, RoundedCornerShape(8.dp)).padding(16.dp)) {
                    Column { Text(title, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp, color = if (bg == Color(0xFFF2F2F2)) Color.Black else Color.White); Text(subtitle, fontSize = 13.sp, color = if (bg == Color(0xFFF2F2F2)) HimuraMuted else Color(0xFFD6D6D6)) }
                }
            }
        }
        Card(Modifier.padding(horizontal = 12.dp, vertical = 4.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(vertical = 12.dp)) { TrustBadges() }
        }
        Row(Modifier.fillMaxWidth().background(Color.White).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Curated for you", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, letterSpacing = 1.sp)
            Spacer(Modifier.weight(1f)); Text("VIEW ALL", color = HimuraNavy, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
        if (products.isEmpty()) {
            Column(Modifier.weight(1f).fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                repeat(4) { Box(Modifier.fillMaxWidth().height(110.dp).background(Color(0xFFECECEC), RoundedCornerShape(16.dp))) }
                Text("Loading best deals for you...", color = HimuraMuted, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        } else if (filtered.isEmpty()) {
            Column(Modifier.weight(1f).fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Text("No products found", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = HimuraInk)
                Text("Try a different search or category", color = HimuraMuted)
            }
        } else {
            LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.weight(1f).padding(horizontal = 5.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
                items(filtered) { product -> ProductCard(product, onFavorite = { viewModel.addFavorite(product) }) { onProduct(product) } }
            }
        }
        if (recommended.isNotEmpty()) {
            Text("Recommended for you", Modifier.padding(14.dp), fontWeight = FontWeight.Bold, fontSize = 17.sp)
            LazyRow(Modifier.padding(horizontal = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(recommended.take(8)) { product ->
                    Card(Modifier.width(150.dp).clickable { onProduct(product) }, colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        ProductImage(product.imageUrls.firstOrNull(), product.title, Modifier.fillMaxWidth().height(100.dp), contentScale = ContentScale.Crop)
                        Column(Modifier.padding(8.dp)) {
                            Text(product.title, maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 12.sp)
                            Text(formatPrice(product.price * 83), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}
