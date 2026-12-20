package mk.ukim.finki.blizu.domain.repository

import kotlinx.coroutines.flow.Flow
import mk.ukim.finki.blizu.domain.model.User

/** Авторизација на корисници. Имплементацијата (Firebase) е во `data`. */
interface AuthRepository {
    /** Тековниот корисник; null ако никој не е најавен. */
    val currentUser: Flow<User?>

    suspend fun login(email: String, password: String): Result<User>

    suspend fun register(name: String, email: String, password: String): Result<User>

    fun logout()
}
