package mk.ukim.finki.blizu.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import mk.ukim.finki.blizu.BlizuApplication
import mk.ukim.finki.blizu.domain.repository.AuthRepository
import mk.ukim.finki.blizu.ui.navigation.Routes

data class MainUiState(val startDestination: String? = null)

/** Го одлучува првиот екран: дома ако корисникот е веќе најавен, инаку најава. */
class MainViewModel(authRepository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val user = authRepository.currentUser.first()
            delay(SPLASH_MIN_MS)
            _state.value = MainUiState(if (user != null) Routes.HOME else Routes.LOGIN)
        }
    }

    companion object {
        private const val SPLASH_MIN_MS = 2000L

        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BlizuApplication
                MainViewModel(app.container.authRepository)
            }
        }
    }
}
