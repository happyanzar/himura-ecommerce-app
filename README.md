# Himura — E-Commerce Platform Android Application

By Anzar — Assignment 3.

## Brand
**Himura** — "Shop Smart. Live Better." Premium black & white monochrome branding: bold white H monogram on black, sharp typography, generous whitespace (Zara/Nike-style minimal e-commerce), adaptive icon (all densities + round), splash screen, consistent Material 3 theme.

## Tech stack
Kotlin, Jetpack Compose, MVVM, Hilt dependency injection, Firebase Authentication, Cloud Firestore, Firebase Storage, Room database, Retrofit + Gson (FakeStore API), Coil image loading, Material 3.

## Features
- Register/Login with Firebase Authentication (email/password) with error handling
- Home screen: product list (image, title, description, price), search, Recommended section from FakeStore API via Retrofit
- Product Details: full description, images, price, uploader name/contact, Add to Favorites
- Upload Product: title, description, price, minimum 3 product images, stored in Firestore
- Favorites: stored locally using Room, separate Favorites tab
- MVVM architecture with clean UI / ViewModel / Repository / Data layers and Hilt DI

## Project structure
```
app/src/main/java/com/anzar/ecommerce/
  MainActivity.kt          Navigation + bottom tabs
  HimuraApp.kt          Hilt application
  data/                    Product model
  data/local/              Room entity, DAO, database
  data/remote/             FakeStore Retrofit API
  data/repository/         Auth + Product repositories
  di/AppModule.kt          Hilt providers
  viewmodel/               AuthViewModel, ProductViewModel
  ui/auth, ui/home, ui/details, ui/upload, ui/favorites
screenshots/               App screen screenshots
```

## How to run
1. Open this folder in Android Studio.
2. Create a Firebase project, enable Authentication (Email/Password), Firestore and Storage.
3. Download `google-services.json` from Firebase Console and place it in `app/`.
4. Sync Gradle and Run on emulator/device.
5. Build APK: Build > Build App Bundle(s) / APK(s) > Build APK(s).

## Screenshots
See `screenshots/` folder and the deployed preview page.

## APK and Demo
- Debug APK: `Anzar_Assignment3.apk` (built with `./gradlew assembleDebug`; google-services plugin is applied only if `app/google-services.json` exists, so demo APK builds without Firebase config — add your own `google-services.json` for live Firebase Auth/Firestore/Storage)
- Demo video: `Anzar_Assignment3_Demo.mp4` showing Login, Home, Product Details, Upload Product and Favorites screens

## UI (Himura brand)
Himura black & white premium branding with custom logo, adaptive launcher icon and splash screen. Header with search bar, circular category row, offer banners, Deals of the Day, 2-column product grid with discount badges, green rating badges, price + MRP strikethrough + % off, product page with gallery dots, highlights, delivery info and sticky Add to Favorites / Buy Now bar, bottom navigation Home / Favorites / Upload / Account, trust badges (Secure Payments, Easy Returns, Fast Delivery), loading skeleton and empty states, polished account screen. Demo login: use "Continue as Guest (Demo Login)" to explore without Firebase config; real Firebase email/password login also implemented.

## Demo mode (no Firebase config needed)
The APK launches and works fully as a demo **without** `google-services.json`:
tap **Continue as Guest** on the login screen to browse sample products,
open details, upload a product (kept in the feed) and save favorites in Room.
Firebase access is guarded/lazy (`di/FirebaseServices.kt`), so the app never
crashes on launch when Firebase is not configured. Add your own
`app/google-services.json` and rebuild to enable live Firebase
Authentication, Firestore and Storage.

## Screenshots
![Logo](screenshots/00_Himura_Logo.png)
![Splash](screenshots/00_Splash.png)
![Login](screenshots/01_Login.png)
![Home](screenshots/02_Home.png)
![Product Details](screenshots/03_ProductDetails.png)
![Upload](screenshots/04_UploadProduct.png)
![Favorites](screenshots/05_Favorites.png)
![Account](screenshots/06_Account.png)
