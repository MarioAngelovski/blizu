package mk.ukim.finki.blizu.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import mk.ukim.finki.blizu.domain.model.User
import mk.ukim.finki.blizu.domain.repository.AuthRepository
import mk.ukim.finki.blizu.ui.appContainer

class HomeViewModel(private val authRepository: AuthRepository) : ViewModel() {

    val user: StateFlow<User?> = authRepository.currentUser
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun logout() = authRepository.logout()

    companion object {
        val Factory = viewModelFactory {
            initializer { HomeViewModel(appContainer.authRepository) }
        }
    }
}
