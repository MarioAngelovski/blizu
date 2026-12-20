package mk.ukim.finki.blizu.ui.auth.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import mk.ukim.finki.blizu.R
import mk.ukim.finki.blizu.core.designsystem.BlizuMark
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

/** Заедничка рамка за најава и регистрација: знак, наслов, форма, подножје со лого. */
@Composable
fun AuthScaffold(
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState()),
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = FinkiDimens.Space5, vertical = FinkiDimens.Space6),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                BlizuMark(Modifier.size(72.dp).align(Alignment.CenterHorizontally))
                Text(
                    title,
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.semantics { heading() },
                )
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
                Spacer(Modifier.height(FinkiDimens.Space2))
                content()
            }
            FinkiFooter()
        }
    }
}

@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    keyboardType: KeyboardType,
    imeAction: ImeAction = ImeAction.Next,
    enabled: Boolean = true,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        singleLine = true,
        enabled = enabled,
        textStyle = MaterialTheme.typography.bodyLarge,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = FinkiDimens.TargetMin),
    )
}

@Composable
fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    imeAction: ImeAction,
    enabled: Boolean = true,
) {
    var visible by rememberSaveable { mutableStateOf(false) }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        singleLine = true,
        enabled = enabled,
        textStyle = MaterialTheme.typography.bodyLarge,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = imeAction),
        trailingIcon = {
            TextButton(onClick = { visible = !visible }) {
                Text(
                    stringResource(if (visible) R.string.password_hide else R.string.password_show),
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = FinkiDimens.TargetMin),
    )
}

/** Ред со текст и врска кон другиот екран („Немате профил? Направи профил“). */
@Composable
fun AuthSwitchRow(question: String, action: String, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(question, style = MaterialTheme.typography.bodyMedium, color = FinkiTheme.extra.inkMuted)
        TextButton(onClick = onClick, modifier = Modifier.heightIn(min = FinkiDimens.TargetMin)) {
            Text(action, style = MaterialTheme.typography.labelLarge, color = FinkiTheme.extra.link)
        }
    }
}

/** Порака за грешка од серверот (на пр. погрешна лозинка). */
@Composable
fun AuthErrorBanner(message: String) {
    val x = FinkiTheme.extra
    Surface(
        color = x.dangerBg,
        contentColor = x.danger,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(message, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(FinkiDimens.Space4))
    }
}
