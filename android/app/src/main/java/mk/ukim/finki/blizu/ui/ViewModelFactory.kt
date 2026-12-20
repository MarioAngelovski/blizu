package mk.ukim.finki.blizu.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import mk.ukim.finki.blizu.BlizuApplication
import mk.ukim.finki.blizu.di.AppContainer

/** Пристап до AppContainer од `initializer { … }` на ViewModel-ите. */
val CreationExtras.appContainer: AppContainer
    get() = (this[APPLICATION_KEY] as BlizuApplication).container
