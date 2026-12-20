package mk.ukim.finki.blizu

import android.app.Application
import mk.ukim.finki.blizu.di.AppContainer

class BlizuApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
