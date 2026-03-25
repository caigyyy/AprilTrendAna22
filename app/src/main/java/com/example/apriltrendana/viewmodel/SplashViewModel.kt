package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

enum class SplashDestination {
    Welcome,
    Main,
}

class SplashViewModel(
    private val sessionRepository: SessionRepository,
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination?>(null)
    val destination: StateFlow<SplashDestination?> = _destination.asStateFlow()

    init {
        viewModelScope.launch {
            delay(1_200)
            val session = sessionRepository.session.first()
            // Only signed-in users skip Welcome. Guests still see Log In / Sign Up on each launch.
            _destination.value =
                if (session.isAuthenticated) SplashDestination.Main else SplashDestination.Welcome
        }
    }
}
