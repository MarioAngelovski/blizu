package mk.ukim.finki.blizu.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import mk.ukim.finki.blizu.domain.model.User
import mk.ukim.finki.blizu.domain.repository.AuthRepository

/** Се користи кога во app/ нема google-services.json: апликацијата работи, но најавата јавува грешка. */
class UnconfiguredAuthRepository : AuthRepository {
    private val error = AuthException("Firebase не е поставен. Додадете app/google-services.json.")

    override val currentUser: Flow<User?> = flowOf(null)
    override suspend fun login(email: String, password: String): Result<User> = Result.failure(error)
    override suspend fun register(name: String, email: String, password: String): Result<User> = Result.failure(error)
    override fun logout() = Unit
}
