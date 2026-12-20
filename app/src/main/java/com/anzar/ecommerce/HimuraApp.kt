package com.anzar.ecommerce
import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp
// NOTE: @HiltAndroidApp intentionally removed from the launch path.
// Hilt modules (di/AppModule.kt) remain in the project for architecture,
// but launch uses manual DI in MainActivity so nothing generated can
// crash the app before the first screen.
class HimuraApp : Application() {
    override fun onCreate() {
        super.onCreate()
        try { FirebaseApp.initializeApp(this) } catch (t: Throwable) {
            Log.w("HimuraApp", "Firebase not configured; demo mode", t)
        }
    }
}
