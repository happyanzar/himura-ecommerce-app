package com.anzar.ecommerce.data.repository
import com.anzar.ecommerce.di.FirebaseServices
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepository @Inject constructor(private val firebase: FirebaseServices) {
    val isFirebaseAvailable: Boolean get() = firebase.auth != null
    val currentUser get() = try { firebase.auth?.currentUser } catch (t: Throwable) { null }

    suspend fun login(email: String, password: String) {
        val auth = firebase.auth ?: throw IllegalStateException(
            "Firebase is not configured in this demo build. Please use Continue as Guest, " +
            "or add google-services.json and rebuild for live login.")
        auth.signInWithEmailAndPassword(email, password).await()
    }
    suspend fun register(email: String, password: String) {
        val auth = firebase.auth ?: throw IllegalStateException(
            "Firebase is not configured in this demo build. Please use Continue as Guest, " +
            "or add google-services.json and rebuild for live registration.")
        auth.createUserWithEmailAndPassword(email, password).await()
    }
    fun logout() { try { firebase.auth?.signOut() } catch (t: Throwable) { /* demo mode */ } }
}
