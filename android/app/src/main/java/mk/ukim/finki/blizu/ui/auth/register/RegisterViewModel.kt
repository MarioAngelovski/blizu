package mk.ukim.finki.blizu.ui.auth.register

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

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirm: String = "",
    val nameInvalid: Boolean = false,
    val emailInvalid: Boolean = false,
    val passwordInvalid: Boolean = false,
    val confirmMismatch: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
    val registered: Boolean = false,
)

class RegisterViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun onNameChange(v: String) = _state.update { it.copy(name = v, nameInvalid = false, error = null) }
    fun onEmailChange(v: String) = _state.update { it.copy(email = v, emailInvalid = false, error = null) }
    fun onPasswordChange(v: String) = _state.update { it.copy(password = v, passwordInvalid = false, error = null) }
    fun onConfirmChange(v: String) = _state.update { it.copy(confirm = v, confirmMismatch = false, error = null) }

    fun register() {
        val s = _state.value
        val checked = s.copy(
            nameInvalid = !AuthValidator.isValidName(s.name),
            emailInvalid = !AuthValidator.isValidEmail(s.email),
            passwordInvalid = !AuthValidator.isValidPassword(s.password),
            confirmMismatch = s.password != s.confirm,
        )
        if (checked.nameInvalid || checked.emailInvalid || checked.passwordInvalid || checked.confirmMismatch) {
            _state.value = checked
            return
        }
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            authRepository.register(s.name, s.email, s.password)
                .onSuccess { _state.update { it.copy(loading = false, registered = true) } }
                .onFailure { e -> _state.update { it.copy(loading = false, error = e.message) } }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { RegisterViewModel(appContainer.authRepository) }
        }
    }
}
