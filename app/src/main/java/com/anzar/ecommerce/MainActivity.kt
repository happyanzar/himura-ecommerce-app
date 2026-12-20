package com.anzar.ecommerce
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import com.anzar.ecommerce.ui.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.room.Room
import com.anzar.ecommerce.data.local.AppDatabase
import com.anzar.ecommerce.data.remote.FakeStoreApi
import com.anzar.ecommerce.data.repository.AuthRepository
import com.anzar.ecommerce.data.repository.ProductRepository
import com.anzar.ecommerce.di.FirebaseServices
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.navigation.compose.*
import com.anzar.ecommerce.data.Product
import com.anzar.ecommerce.ui.auth.AuthScreen
import com.anzar.ecommerce.ui.details.ProductDetailsScreen
import com.anzar.ecommerce.ui.favorites.FavoritesScreen
import com.anzar.ecommerce.ui.home.HomeScreen
import com.anzar.ecommerce.ui.upload.UploadScreen
import com.anzar.ecommerce.viewmodel.*
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { HimuraTheme { AppNavigation() } } }
}
@Composable fun AppNavigation() {
 var showSplash by remember { mutableStateOf(true) }
 LaunchedEffect(Unit) { delay(800); showSplash = false }
 if (showSplash) { SplashScreen(); return }
 val context = LocalContext.current.applicationContext
 val authViewModel: AuthViewModel = remember { AuthViewModel(AuthRepository(FirebaseServices(context))) }
 val loggedIn by authViewModel.loggedIn.collectAsState()
 if (!loggedIn) { AuthScreen(authViewModel); return }
 // ProductViewModel (Room + network) is only created after login/guest,
 // so nothing heavy or crash-prone runs during launch.
 val productViewModel: ProductViewModel = remember {
  val db = Room.databaseBuilder(context, AppDatabase::class.java, "ecommerce.db").fallbackToDestructiveMigration().build()
  val api = Retrofit.Builder().baseUrl("https://fakestoreapi.com/").addConverterFactory(GsonConverterFactory.create()).build().create(FakeStoreApi::class.java)
  ProductViewModel(ProductRepository(FirebaseServices(context), db.favoriteDao(), api))
 }
 val navController = rememberNavController()
 var selected by remember { mutableStateOf<Product?>(null) }
 val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
 Scaffold(containerColor = HimuraBg, bottomBar = { NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
  NavigationBarItem(selected = currentRoute == "home", onClick = { navController.navigate("home") { launchSingleTop = true } }, label = { Text("Home") }, icon = { Icon(Icons.Filled.Home, "Home") })
  NavigationBarItem(selected = currentRoute == "upload", onClick = { navController.navigate("upload") { launchSingleTop = true } }, label = { Text("Upload") }, icon = { Icon(Icons.Filled.Add, "Upload") })
  NavigationBarItem(selected = currentRoute == "favorites", onClick = { navController.navigate("favorites") { launchSingleTop = true } }, label = { Text("Favorites") }, icon = { Icon(Icons.Filled.Favorite, "Favorites") })
  NavigationBarItem(selected = currentRoute == "account", onClick = { navController.navigate("account") { launchSingleTop = true } }, label = { Text("Account") }, icon = { Icon(Icons.Filled.Person, "Account") })
 } }) { padding ->
  NavHost(navController, startDestination = "home", Modifier.padding(padding)) {
   composable("home") { HomeScreen(productViewModel) { selected = it; navController.navigate("details") } }
   composable("details") { selected?.let { ProductDetailsScreen(it, productViewModel) { navController.popBackStack() } } }
   composable("upload") { UploadScreen(productViewModel) }
   composable("favorites") { FavoritesScreen(productViewModel) }
   composable("account") { AccountScreen { authViewModel.logout() } }
  }
 }
}

@Composable fun SplashScreen() {
    Box(Modifier.fillMaxSize().background(HimuraGradient), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            HimuraLogo(84.dp, showText = false)
            Spacer(Modifier.height(20.dp))
            Text("HIMURA", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 6.sp)
            Text("Shop Smart. Live Better.", color = Color(0xFFBDBDBD), fontSize = 14.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(36.dp))
            CircularProgressIndicator(color = HimuraGold)
        }
        Text("v1.1  •  Made in India", color = Color(0xFF9E9E9E), fontSize = 12.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(28.dp))
    }
}

@Composable fun AccountScreen(onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().background(HimuraBg)) {
        Box(Modifier.fillMaxWidth().background(HimuraGradient).padding(24.dp)) {
            Column { HimuraLogo(44.dp); Spacer(Modifier.height(20.dp))
                Text("Hello, Anzar", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                Text("anzar@example.com  •  Himura Premium Member", color = Color(0xFFBDBDBD), fontSize = 13.sp) }
        }
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf("My Orders" to "Track, return or buy again", "My Favorites" to "Products saved in Room database", "My Addresses" to "Home - Mira Road East", "Payments" to "UPI, cards and Cash on Delivery", "Help & Support" to "24x7 customer care").forEach { (title, sub) ->
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                    Column(Modifier.padding(18.dp)) { Text(title, fontWeight = FontWeight.Bold, color = HimuraInk); Text(sub, color = HimuraMuted, fontSize = 13.sp) }
                }
            }
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(18.dp)) { TrustBadges() }
            }
            Button(onClick = onLogout, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = HimuraNavy)) { Text("Logout", fontWeight = FontWeight.Bold) }
        }
    }
}
