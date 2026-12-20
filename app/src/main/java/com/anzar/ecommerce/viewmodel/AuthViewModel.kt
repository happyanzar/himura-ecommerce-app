package com.anzar.ecommerce.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anzar.ecommerce.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel class AuthViewModel @Inject constructor(private val repo: AuthRepository) : ViewModel() {
 val message = MutableStateFlow<String?>(null)
 val loggedIn = MutableStateFlow(try { repo.currentUser != null } catch (t: Throwable) { false })
 fun login(email: String, password: String) {
   if (email.isBlank() || password.isBlank()) { message.value = "Please enter email and password"; return }
   viewModelScope.launch { try { repo.login(email.trim(), password); loggedIn.value = true; message.value = null }
     catch (t: Throwable) { message.value = t.message ?: "Login failed" } }
 }
 fun register(email: String, password: String) {
   if (email.isBlank() || password.length < 6) { message.value = "Enter email and a password of at least 6 characters"; return }
   viewModelScope.launch { try { repo.register(email.trim(), password); loggedIn.value = true; message.value = null }
     catch (t: Throwable) { message.value = t.message ?: "Registration failed" } }
 }
 fun guestLogin() { loggedIn.value = true; message.value = null }
 fun logout() { try { repo.logout() } catch (t: Throwable) { }; loggedIn.value = false }
}
