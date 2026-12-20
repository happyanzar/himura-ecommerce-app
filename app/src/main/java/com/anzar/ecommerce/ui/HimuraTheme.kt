package com.anzar.ecommerce.ui
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.layout.ContentScale
import coil.compose.SubcomposeAsyncImage

val HimuraNavy = Color(0xFF0A0A0A) // monochrome primary (black)
val HimuraDeepNavy = Color(0xFF000000)
val HimuraTeal = Color(0xFF111111) // monochrome accent
val HimuraGold = Color(0xFFFFFFFF)
val HimuraGreen = Color(0xFF1E8E3E)
val HimuraBg = Color(0xFFFAFAFA)
val HimuraInk = Color(0xFF111111)
val HimuraMuted = Color(0xFF737373)
val HimuraGradient = Brush.linearGradient(listOf(Color.Black, Color(0xFF1A1A1A), Color(0xFF2B2B2B)))

fun formatPrice(price: Double): String = "\u20B9" + String.format("%,.0f", price)

@Composable fun HimuraLogo(size: Dp = 44.dp, showText: Boolean = true, light: Boolean = true) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(size).clip(RoundedCornerShape(size / 12)).background(Color.Black), contentAlignment = Alignment.Center) {
            Text("H", color = Color.White, fontSize = (size.value * 0.58f).sp, fontWeight = FontWeight.ExtraBold)
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth(0.55f).height(2.dp).background(Color.White))
        }
        if (showText) {
            Spacer(Modifier.width(10.dp))
            Column {
                Text("HIMURA", color = if (light) Color.White else HimuraNavy, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
                Text("SHOP SMART. LIVE BETTER.", color = if (light) Color(0xFFBDBDBD) else HimuraMuted, fontSize = 10.sp, letterSpacing = 1.sp)
            }
        }
    }
}

@Composable fun TrustBadges(modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        listOf("Secure\nPayments", "Easy\nReturns", "Fast\nDelivery", "Genuine\nProducts").forEach {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(38.dp).clip(RoundedCornerShape(50)).background(Color(0xFFF0F0F0)), contentAlignment = Alignment.Center) {
                    Text("\u2713", color = Color.Black, fontWeight = FontWeight.ExtraBold)
                }
                Spacer(Modifier.height(4.dp))
                Text(it, fontSize = 10.sp, color = HimuraMuted, lineHeight = 12.sp)
            }
        }
    }
}

@Composable fun HimuraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(primary = HimuraNavy, secondary = HimuraTeal, tertiary = HimuraGold, background = HimuraBg, surface = Color.White, onPrimary = Color.White, onBackground = HimuraInk),
        typography = Typography(
            headlineMedium = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold, color = HimuraInk),
            titleMedium = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = HimuraInk),
            bodyMedium = MaterialTheme.typography.bodyMedium.copy(color = HimuraInk)
        ),
        content = content
    )
}

/** Loads bundled asset images (file:///android_asset/...) and remote URLs.
 *  Shows a professional black & white Himura placeholder while loading / on error,
 *  so a product card is never blank. */
@Composable fun ProductImage(model: String?, contentDescription: String?, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Crop) {
    SubcomposeAsyncImage(
        model = model,
        contentDescription = contentDescription,
        modifier = modifier.background(Color(0xFFF0F0F0)),
        contentScale = contentScale,
        loading = { HimuraImagePlaceholder() },
        error = { HimuraImagePlaceholder() }
    )
}

@Composable fun HimuraImagePlaceholder() {
    Box(Modifier.fillMaxSize().background(Color(0xFFF0F0F0)), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(44.dp).clip(RoundedCornerShape(8.dp)).background(Color.Black), contentAlignment = Alignment.Center) {
                Text("H", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(Modifier.height(6.dp))
            Text("HIMURA", color = HimuraMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        }
    }
}
