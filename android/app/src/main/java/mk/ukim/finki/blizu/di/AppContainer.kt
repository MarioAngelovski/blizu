package mk.ukim.finki.blizu.di

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import mk.ukim.finki.blizu.data.repository.FirebaseAuthRepository
import mk.ukim.finki.blizu.data.repository.UnconfiguredAuthRepository
import mk.ukim.finki.blizu.domain.repository.AuthRepository

/**
 * Рачно вбризгување на зависности (manual DI). Сите зависности на апликацијата се креираат тука,
 * за ViewModel-ите да зависат само од интерфејсите во `domain`.
 */
class AppContainer(context: Context) {
    val authRepository: AuthRepository =
        if (FirebaseApp.getApps(context).isNotEmpty() || FirebaseApp.initializeApp(context) != null) {
            FirebaseAuthRepository(FirebaseAuth.getInstance())
        } else {
            UnconfiguredAuthRepository()
        }
}
