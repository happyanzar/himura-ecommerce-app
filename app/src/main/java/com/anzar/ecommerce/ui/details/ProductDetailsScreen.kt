package com.anzar.ecommerce.ui.details
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.ui.*
import com.anzar.ecommerce.ui.home.RatingBadge
import com.anzar.ecommerce.viewmodel.ProductViewModel

@Composable fun ProductDetailsScreen(product: Product, viewModel: ProductViewModel, onBack: () -> Unit = {}) {
    val discount = if (product.mrp > product.price) ((product.mrp - product.price) / product.mrp * 100).toInt() else 0
    Column(Modifier.fillMaxSize().background(Color.White)) {
        Row(Modifier.fillMaxWidth().background(HimuraGradient).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White) }
            HimuraLogo(34.dp, showText = false); Spacer(Modifier.width(10.dp)); Text("Himura", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.weight(1f)); Icon(Icons.Filled.ShoppingCart, null, tint = Color.White)
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            ProductImage(product.imageUrls.firstOrNull(), product.title, Modifier.fillMaxWidth().height(320.dp), contentScale = ContentScale.Crop)
            Row(Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center) {
                repeat(3) { i -> Box(Modifier.padding(3.dp).size(8.dp).background(if (i == 0) HimuraNavy else Color.LightGray, RoundedCornerShape(50))) }
            }
            Column(Modifier.padding(18.dp)) {
                Text(product.category, color = HimuraNavy, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(product.title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp)); RatingBadge(product.rating)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(formatPrice(product.price), fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    if (product.mrp > 0) { Spacer(Modifier.width(10.dp)); Text(formatPrice(product.mrp), color = Color.Gray, textDecoration = TextDecoration.LineThrough); Spacer(Modifier.width(8.dp)); Text("$discount% off", color = HimuraGreen, fontWeight = FontWeight.Bold) }
                }
                Text("Inclusive of all taxes", color = Color.Gray, fontSize = 12.sp)
                Spacer(Modifier.height(14.dp))
                Text("FREE delivery tomorrow, 9 AM - 9 PM", color = HimuraGreen, fontWeight = FontWeight.Bold)
                Text("Cash on Delivery available | 7 days easy return", fontSize = 13.sp)
                Spacer(Modifier.height(14.dp)); TrustBadges()
                Spacer(Modifier.height(16.dp)); HorizontalDivider(); Spacer(Modifier.height(16.dp))
                Text("Highlights", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("\u2022 Brand warranty included")
                Text("\u2022 7 days easy return policy")
                Text("\u2022 Cash on Delivery available")
                Spacer(Modifier.height(16.dp))
                Text("Product Description", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(product.description)
                Spacer(Modifier.height(16.dp)); HorizontalDivider(); Spacer(Modifier.height(16.dp))
                Text("Seller Information", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Sold by: " + product.uploaderName)
                Text("Contact: " + product.uploaderContact)
            }
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = { viewModel.addFavorite(product) }, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Filled.Favorite, null, tint = Color.Red); Spacer(Modifier.width(6.dp)); Text("Add to Favorites")
            }
            Button(onClick = { }, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = HimuraTeal)) {
                Text("Buy Now", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
