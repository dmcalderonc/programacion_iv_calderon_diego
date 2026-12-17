// presentation/ui/auth/AuthUiState.kt
package com.calderon.shopapp.presentation.ui.auth

import com.calderon.shopapp.domain.model.LoggedUser

sealed interface AuthUiState {
    data object Idle        : AuthUiState
    data object Loading     : AuthUiState
    data class  Success(val user: LoggedUser) : AuthUiState
    data class  Error(val message: String)    : AuthUiState
}
