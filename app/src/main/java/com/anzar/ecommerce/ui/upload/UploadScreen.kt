package com.anzar.ecommerce.ui.upload
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.ui.*
import com.anzar.ecommerce.ui.HimuraTeal
import com.anzar.ecommerce.viewmodel.ProductViewModel

@Composable fun UploadScreen(viewModel: ProductViewModel) {
    var title by remember { mutableStateOf("") }; var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }; var category by remember { mutableStateOf("Electronics") }
    var image1 by remember { mutableStateOf("") }; var image2 by remember { mutableStateOf("") }; var image3 by remember { mutableStateOf("") }
    var done by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(HimuraBg)) {
        Box(Modifier.fillMaxWidth().background(HimuraGradient).padding(18.dp)) { Column { HimuraLogo(36.dp); Spacer(Modifier.height(10.dp)); Text("Sell on Himura", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold); Text("Reach millions of Himura customers", color = Color(0xFFBDBDBD), fontSize = 12.sp) } }
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(18.dp)) {
                    Text("Upload Product", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    OutlinedTextField(title, { title = it }, label = { Text("Product title") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(description, { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(price, { price = it }, label = { Text("Price (Rs.)") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Electronics", "Fashion", "Home").forEach { cat -> FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat) }) }
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(image1, { image1 = it }, label = { Text("Product image URL 1") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(image2, { image2 = it }, label = { Text("Product image URL 2") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(image3, { image3 = it }, label = { Text("Product image URL 3") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(18.dp))
                    Button(onClick = {
                        viewModel.upload(Product(title = title, description = description, price = price.toDoubleOrNull() ?: 0.0, mrp = (price.toDoubleOrNull() ?: 0.0) * 1.6, imageUrls = listOf(image1, image2, image3), uploaderName = "Anzar", uploaderContact = "anzar@example.com", category = category))
                        done = true
                    }, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = HimuraTeal)) {
                        Text("Upload Product", fontWeight = FontWeight.Bold)
                    }
                    if (done) { Spacer(Modifier.height(12.dp)); Text("Product uploaded successfully!", color = Color(0xFF388E3C), fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
