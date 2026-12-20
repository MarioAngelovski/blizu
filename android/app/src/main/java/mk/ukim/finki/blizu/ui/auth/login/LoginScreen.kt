package mk.ukim.finki.blizu.ui.auth.login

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
fun LoginScreen(
    onLoggedIn: () -> Unit,
    onGoToRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.loggedIn) { if (state.loggedIn) onLoggedIn() }
    LoginContent(
        state = state,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onLogin = viewModel::login,
        onGoToRegister = onGoToRegister,
    )
}

@Composable
private fun LoginContent(
    state: LoginUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogin: () -> Unit,
    onGoToRegister: () -> Unit,
) {
    AuthScaffold(
        title = stringResource(R.string.login_title),
        subtitle = stringResource(R.string.login_subtitle),
    ) {
        AuthTextField(
            value = state.email,
            onValueChange = onEmailChange,
            label = stringResource(R.string.field_email),
            error = if (state.emailInvalid) stringResource(R.string.error_email_invalid) else null,
            keyboardType = KeyboardType.Email,
            enabled = !state.loading,
        )
        PasswordField(
            value = state.password,
            onValueChange = onPasswordChange,
            label = stringResource(R.string.field_password),
            error = if (state.passwordInvalid) stringResource(R.string.error_password_short) else null,
            imeAction = ImeAction.Done,
            enabled = !state.loading,
        )
        state.error?.let { AuthErrorBanner(it) }
        FinkiPrimaryButton(
            text = stringResource(R.string.login_action),
            onClick = onLogin,
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
        )
        AuthSwitchRow(
            question = stringResource(R.string.login_no_account),
            action = stringResource(R.string.login_go_register),
            onClick = onGoToRegister,
        )
    }
}

@Preview(name = "Најава – светла", widthDp = 360, heightDp = 800)
@Preview(name = "Најава – темна", widthDp = 360, heightDp = 800, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun LoginPreview() = FinkiTheme {
    LoginContent(LoginUiState(email = "ana@example.com"), {}, {}, {}, {})
}
