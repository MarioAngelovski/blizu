package mk.ukim.finki.blizu.ui.home

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import mk.ukim.finki.blizu.R
import mk.ukim.finki.blizu.core.designsystem.ActionTile
import mk.ukim.finki.blizu.core.designsystem.FinkiDimens
import mk.ukim.finki.blizu.core.designsystem.FinkiFooter
import mk.ukim.finki.blizu.core.designsystem.FinkiOutlinedButton
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme

@Composable
fun HomeScreen(
    onLoggedOut: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory),
) {
    val user by viewModel.user.collectAsStateWithLifecycle()
    HomeContent(
        name = user?.displayName?.takeIf { it.isNotBlank() } ?: user?.email.orEmpty(),
        onLogout = {
            viewModel.logout()
            onLoggedOut()
        },
    )
}

@Composable
private fun HomeContent(name: String, onLogout: () -> Unit) {
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val soon = stringResource(R.string.home_coming_soon)
    val comingSoon: () -> Unit = { scope.launch { snackbar.showSnackbar(soon) } }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(FinkiDimens.Space5),
                verticalArrangement = Arrangement.spacedBy(FinkiDimens.Space4),
            ) {
                Text(
                    stringResource(R.string.home_greeting, name),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    stringResource(R.string.home_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = FinkiTheme.extra.inkMuted,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space4)) {
                    ActionTile(stringResource(R.string.home_tile_reminders), Icons.Rounded.Notifications, comingSoon, Modifier.weight(1f))
                    ActionTile(stringResource(R.string.home_tile_contacts), Icons.Rounded.Phone, comingSoon, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(FinkiDimens.Space4)) {
                    ActionTile(stringResource(R.string.home_tile_profile), Icons.Rounded.Person, comingSoon, Modifier.weight(1f))
                    ActionTile(stringResource(R.string.home_tile_sos), Icons.Rounded.Call, comingSoon, Modifier.weight(1f), emergency = true)
                }
                FinkiOutlinedButton(
                    text = stringResource(R.string.logout),
                    onClick = onLogout,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            FinkiFooter()
        }
    }
}

@Preview(name = "Дома – светла", widthDp = 360, heightDp = 800)
@Preview(name = "Дома – темна", widthDp = 360, heightDp = 800, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun HomePreview() = FinkiTheme { HomeContent(name = "Ана", onLogout = {}) }
