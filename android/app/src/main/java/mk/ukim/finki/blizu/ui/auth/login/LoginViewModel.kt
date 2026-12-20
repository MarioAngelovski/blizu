package mk.ukim.finki.blizu.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import mk.ukim.finki.blizu.domain.repository.AuthRepository
import mk.ukim.finki.blizu.domain.validation.AuthValidator
import mk.ukim.finki.blizu.ui.appContainer

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailInvalid: Boolean = false,
    val passwordInvalid: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
    val loggedIn: Boolean = false,
)

class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun onEmailChange(value: String) = _state.update { it.copy(email = value, emailInvalid = false, error = null) }
    fun onPasswordChange(value: String) = _state.update { it.copy(password = value, passwordInvalid = false, error = null) }

    fun login() {
        val s = _state.value
        val emailInvalid = !AuthValidator.isValidEmail(s.email)
        val passwordInvalid = !AuthValidator.isValidPassword(s.password)
        if (emailInvalid || passwordInvalid) {
            _state.update { it.copy(emailInvalid = emailInvalid, passwordInvalid = passwordInvalid) }
            return
        }
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            authRepository.login(s.email, s.password)
                .onSuccess { _state.update { it.copy(loading = false, loggedIn = true) } }
                .onFailure { e -> _state.update { it.copy(loading = false, error = e.message) } }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { LoginViewModel(appContainer.authRepository) }
        }
    }
}
