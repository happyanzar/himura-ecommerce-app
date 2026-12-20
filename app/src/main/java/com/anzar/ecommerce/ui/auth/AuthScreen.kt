package com.anzar.ecommerce.ui.auth
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anzar.ecommerce.ui.*
import com.anzar.ecommerce.viewmodel.AuthViewModel

@Composable fun AuthScreen(viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLogin by remember { mutableStateOf(true) }
    val message by viewModel.message.collectAsState()
    Column(Modifier.fillMaxSize().background(HimuraBg).verticalScroll(rememberScrollState())) {
        Box(Modifier.fillMaxWidth().background(HimuraGradient).padding(horizontal = 28.dp, vertical = 36.dp)) {
            Column {
                HimuraLogo(56.dp)
                Spacer(Modifier.height(22.dp))
                Text("Welcome to Himura", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Text("Millions of products. Honest prices. Delivered fast.", color = Color(0xFFBDBDBD), fontSize = 14.sp)
                Spacer(Modifier.height(18.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Free Delivery", "Easy Returns", "Secure Pay").forEach {
                        Text(it, color = HimuraDeepNavy, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.background(HimuraGold, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 5.dp))
                    }
                }
            }
        }
        Card(Modifier.padding(18.dp), shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(6.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(22.dp)) {
                Text(if (isLogin) "Login to your account" else "Create your account", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = HimuraInk)
                Text(if (isLogin) "Access orders, favorites and personalised deals" else "Join Himura for faster checkout and member offers", color = HimuraMuted, fontSize = 13.sp)
                Spacer(Modifier.height(18.dp))
                OutlinedTextField(email, { email = it }, label = { Text("Email address") }, modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp))
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp), visualTransformation = PasswordVisualTransformation())
                message?.let { Spacer(Modifier.height(12.dp)); Text(it, color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                Spacer(Modifier.height(18.dp))
                Button(onClick = { if (isLogin) viewModel.login(email, password) else viewModel.register(email, password) },
                    modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HimuraTeal)) {
                    Text(if (isLogin) "Login Securely" else "Create Account", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(onClick = { viewModel.guestLogin() }, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp)) {
                    Text("Continue as Guest", color = HimuraNavy, fontWeight = FontWeight.Bold)
                }
                TextButton(onClick = { isLogin = !isLogin }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text(if (isLogin) "New to Himura? Create account" else "Already have an account? Login", color = HimuraNavy, fontWeight = FontWeight.Bold)
                }
            }
        }
        Card(Modifier.padding(horizontal = 18.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(18.dp)) { TrustBadges() }
        }
        Spacer(Modifier.height(18.dp))
        Text("Secure login powered by Firebase Authentication", Modifier.align(Alignment.CenterHorizontally), color = HimuraMuted, fontSize = 12.sp)
        Spacer(Modifier.height(24.dp))
    }
}
