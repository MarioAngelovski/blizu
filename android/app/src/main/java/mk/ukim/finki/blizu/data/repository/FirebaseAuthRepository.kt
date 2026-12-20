package mk.ukim.finki.blizu.data.repository

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import mk.ukim.finki.blizu.domain.model.User
import mk.ukim.finki.blizu.domain.repository.AuthRepository

class FirebaseAuthRepository(private val auth: FirebaseAuth) : AuthRepository {

    override val currentUser: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { trySend(it.currentUser?.toUser()) }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, password: String): Result<User> = runAuth {
        val result = auth.signInWithEmailAndPassword(email.trim(), password).await()
        requireNotNull(result.user).toUser()
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> = runAuth {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
        val user = requireNotNull(result.user)
        user.updateProfile(userProfileChangeRequest { displayName = name.trim() }).await()
        user.toUser().copy(displayName = name.trim())
    }

    override fun logout() = auth.signOut()

    private fun FirebaseUser.toUser() = User(id = uid, email = email.orEmpty(), displayName = displayName)

    /** Ги претвора грешките од Firebase во пораки на македонски. */
    private inline fun runAuth(block: () -> User): Result<User> =
        try {
            Result.success(block())
        } catch (e: Exception) {
            val message = when (e) {
                is FirebaseAuthWeakPasswordException -> "Лозинката е преслаба."
                is FirebaseAuthUserCollisionException -> "Веќе постои профил со оваа е-пошта."
                is FirebaseAuthInvalidUserException,
                is FirebaseAuthInvalidCredentialsException -> "Погрешна е-пошта или лозинка."
                is FirebaseNetworkException -> "Нема интернет врска. Обидете се повторно."
                else -> "Нешто тргна наопаку. Обидете се повторно."
            }
            Result.failure(AuthException(message, e))
        }
}

class AuthException(message: String, cause: Throwable? = null) : Exception(message, cause)
