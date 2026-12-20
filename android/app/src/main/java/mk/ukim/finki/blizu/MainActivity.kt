package mk.ukim.finki.blizu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mk.ukim.finki.blizu.core.designsystem.FinkiSplashScreen
import mk.ukim.finki.blizu.core.designsystem.FinkiTheme
import mk.ukim.finki.blizu.ui.MainViewModel
import mk.ukim.finki.blizu.ui.navigation.BlizuNavHost

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()                 // системски splash: знакот врз finki_cream
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinkiTheme {
                val state by viewModel.state.collectAsStateWithLifecycle()
                val start = state.startDestination
                if (start == null) {
                    FinkiSplashScreen(moduleName = stringResource(R.string.module_name))
                } else {
                    BlizuNavHost(startDestination = start)
                }
            }
        }
    }
}
