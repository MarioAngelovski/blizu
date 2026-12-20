package mk.ukim.finki.blizu.ui.auth.register

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import mk.ukim.finki.blizu.R
import mk.ukim.finki.blizu.core.designsystem.FinkiPrimaryButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.ui.auth.components.AuthErrorBanner
import mk.ukim.finki.blizu.ui.auth.components.AuthScaffold
import mk.ukim.finki.blizu.ui.auth.components.AuthSwitchRow
import mk.ukim.finki.blizu.ui.auth.components.AuthTextField
import mk.ukim.finki.blizu.ui.auth.components.PasswordField

@Composable
fun RegisterScreen(
    onRegistered: () -> Unit,
    onGoToLogin: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = RegisterViewModel.Factory),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.registered) { if (state.registered) onRegistered() }
    RegisterContent(state, viewModel, onGoToLogin)
}

@Composable
private fun RegisterContent(state: RegisterUiState, actions: RegisterViewModel?, onGoToLogin: () -> Unit) {
    AuthScaffold(
        title = stringResource(R.string.register_title),
        subtitle = stringResource(R.string.register_subtitle),
    ) {
        AuthTextField(
            value = state.name,
            onValueChange = { actions?.onNameChange(it) },
            label = stringResource(R.string.field_name),
            error = if (state.nameInvalid) stringResource(R.string.error_name_empty) else null,
            keyboardType = KeyboardType.Text,
            enabled = !state.loading,
        )
        AuthTextField(
            value = state.email,
            onValueChange = { actions?.onEmailChange(it) },
            label = stringResource(R.string.field_email),
            error = if (state.emailInvalid) stringResource(R.string.error_email_invalid) else null,
            keyboardType = KeyboardType.Email,
            enabled = !state.loading,
        )
        PasswordField(
            value = state.password,
            onValueChange = { actions?.onPasswordChange(it) },
            label = stringResource(R.string.field_password),
            error = if (state.passwordInvalid) stringResource(R.string.error_password_short) else null,
            imeAction = ImeAction.Next,
            enabled = !state.loading,
        )
        PasswordField(
            value = state.confirm,
            onValueChange = { actions?.onConfirmChange(it) },
            label = stringResource(R.string.field_password_confirm),
            error = if (state.confirmMismatch) stringResource(R.string.error_password_mismatch) else null,
            imeAction = ImeAction.Done,
            enabled = !state.loading,
        )
        state.error?.let { AuthErrorBanner(it) }
        FinkiPrimaryButton(
            text = stringResource(R.string.register_action),
            onClick = { actions?.register() },
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
        )
        AuthSwitchRow(
            question = stringResource(R.string.register_have_account),
            action = stringResource(R.string.register_go_login),
            onClick = onGoToLogin,
        )
    }
}

@Preview(name = "Регистрација – светла", widthDp = 360, heightDp = 900)
@Preview(name = "Регистрација – темна", widthDp = 360, heightDp = 900, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun RegisterPreview() = FinkiTheme {
    RegisterContent(RegisterUiState(name = "Ана Петровска", passwordInvalid = true), null, {})
}
