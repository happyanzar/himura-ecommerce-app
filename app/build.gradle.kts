plugins { id("com.android.application"); id("org.jetbrains.kotlin.android"); id("org.jetbrains.kotlin.plugin.compose"); id("com.google.dagger.hilt.android"); id("com.google.devtools.ksp") }
android { namespace = "com.anzar.ecommerce"; compileSdk = 34
 defaultConfig { applicationId = "com.anzar.ecommerce"; minSdk = 24; targetSdk = 34; versionCode = 2; versionName = "1.1" }
 buildTypes { release { isMinifyEnabled = false } }
 buildFeatures { compose = true }
 testOptions { unitTests { isIncludeAndroidResources = true } }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" } }
dependencies {
 implementation(platform("androidx.compose:compose-bom:2024.09.00"))
 implementation("androidx.activity:activity-compose:1.9.2")
 implementation("androidx.compose.material3:material3")
 implementation("androidx.compose.material:material-icons-core:1.7.0")
 implementation("androidx.compose.ui:ui"); implementation("androidx.compose.ui:ui-tooling-preview")
 implementation("androidx.navigation:navigation-compose:2.7.7")
 implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
 implementation("com.google.dagger:hilt-android:2.52"); ksp("com.google.dagger:hilt-compiler:2.52")
 implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
 implementation("androidx.room:room-runtime:2.6.1"); implementation("androidx.room:room-ktx:2.6.1"); ksp("androidx.room:room-compiler:2.6.1")
 implementation(platform("com.google.firebase:firebase-bom:33.3.0"))
 implementation("com.google.firebase:firebase-auth-ktx"); implementation("com.google.firebase:firebase-firestore-ktx"); implementation("com.google.firebase:firebase-storage-ktx")
 implementation("com.squareup.retrofit2:retrofit:2.11.0"); implementation("com.squareup.retrofit2:converter-gson:2.11.0")
 implementation("io.coil-kt:coil-compose:2.7.0")
 implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
 testImplementation("junit:junit:4.13.2")
 testImplementation("org.robolectric:robolectric:4.13")
 testImplementation("androidx.test:core-ktx:1.6.1")
}

// Apply google-services only when Firebase config exists (demo APK builds without it)
if (file("google-services.json").exists()) { apply(plugin = "com.google.gms.google-services") }
