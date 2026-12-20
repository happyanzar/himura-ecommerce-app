package com.anzar.ecommerce.di

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Safe, lazy access to Firebase.
 *
 * The demo APK is built without `google-services.json`, so the default
 * FirebaseApp is never initialised. Calling FirebaseAuth.getInstance() /
 * FirebaseFirestore.getInstance() in that state throws
 * IllegalStateException("Default FirebaseApp is not initialized") and
 * crashed the app on launch. Everything here is therefore nullable and
 * guarded: with a real google-services.json the live Firebase instances
 * are returned; without one, [auth]/[firestore] are null and the app runs
 * in offline demo mode (guest login + sample products + Room favorites).
 */
@Singleton
class FirebaseServices @Inject constructor(
    @ApplicationContext private val context: Context
) {
    val isAvailable: Boolean by lazy {
        try {
            FirebaseApp.getApps(context).isNotEmpty() ||
                FirebaseApp.initializeApp(context) != null
        } catch (t: Throwable) {
            Log.w(TAG, "Firebase not configured, running in demo mode", t)
            false
        }
    }

    val auth: FirebaseAuth? by lazy {
        if (!isAvailable) null
        else try { FirebaseAuth.getInstance() } catch (t: Throwable) {
            Log.w(TAG, "FirebaseAuth unavailable", t); null
        }
    }

    val firestore: FirebaseFirestore? by lazy {
        if (!isAvailable) null
        else try { FirebaseFirestore.getInstance() } catch (t: Throwable) {
            Log.w(TAG, "Firestore unavailable", t); null
        }
    }

    companion object { private const val TAG = "HimuraFirebase" }
}
