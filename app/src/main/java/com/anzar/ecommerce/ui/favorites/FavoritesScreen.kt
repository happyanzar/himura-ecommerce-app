package com.anzar.ecommerce.ui.favorites
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anzar.ecommerce.ui.*
import com.anzar.ecommerce.ui.formatPrice
import com.anzar.ecommerce.viewmodel.ProductViewModel

@Composable fun FavoritesScreen(viewModel: ProductViewModel) {
    val favorites by viewModel.favorites.collectAsState()
    Column(Modifier.fillMaxSize().background(HimuraBg)) {
        Box(Modifier.fillMaxWidth().background(HimuraGradient).padding(18.dp)) { Column { HimuraLogo(36.dp); Spacer(Modifier.height(10.dp)); Text("My Favorites", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold); Text("Saved on this device with Room", color = Color(0xFFBDBDBD), fontSize = 12.sp) } }
        if (favorites.isEmpty()) {
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Icon(Icons.Filled.Favorite, null, tint = Color.LightGray, modifier = Modifier.size(70.dp))
                Spacer(Modifier.height(12.dp)); Text("No favorites yet", fontWeight = FontWeight.Bold)
                Text("Tap the heart icon on any product", color = Color.Gray)
            }
        } else {
            LazyColumn(Modifier.padding(12.dp)) {
                items(favorites) { fav ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Row(Modifier.padding(12.dp)) {
                            ProductImage(fav.imageUrl, fav.title, Modifier.size(90.dp), contentScale = ContentScale.Crop)
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(fav.title, fontWeight = FontWeight.Bold)
                                Text(formatPrice(fav.price), fontWeight = FontWeight.Bold)
                                Text("Sold by " + fav.uploaderName, color = Color.Gray, fontSize = 12.sp)
                                TextButton(onClick = { viewModel.removeFavorite(fav) }) { Text("Remove", color = Color.Red) }
                            }
                            Icon(Icons.Filled.Favorite, null, tint = Color.Red)
                        }
                    }
                }
            }
        }
    }
}
