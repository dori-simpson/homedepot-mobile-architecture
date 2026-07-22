package com.homedepot.cart.ui

import com.homedepot.cart.network.CartRepository
import com.homedepot.cart.network.ResilienceInterceptor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

sealed class CartUiState {
    object Loading : CartUiState()
    data class Success(val cartId: String, val itemCount: Int, val subtotal: Double) : CartUiState()
    data class Error(val message: String) : CartUiState()
}

class CartViewModel(
    private val cartRepository: CartRepository = CartRepository(),
    private val resilienceInterceptor: ResilienceInterceptor = ResilienceInterceptor(),
    private val scope: CoroutineScope = CoroutineScope(Dispatchers.IO)
) {
    private val _uiState = MutableStateFlow<CartUiState>(CartUiState.Loading)
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    fun loadCart() {
        scope.launch {
            _uiState.value = CartUiState.Loading
            try {
                val result = resilienceInterceptor.executeWithRetry {
                    cartRepository.getCartWithFallback()
                }
                
                result.fold(
                    onSuccess = { data ->
                        _uiState.value = CartUiState.Success(
                            cartId = data["id"] as? String ?: "unknown",
                            itemCount = data["itemCount"] as? Int ?: 0,
                            subtotal = data["subtotal"] as? Double ?: 0.0
                        )
                    },
                    onFailure = { exception ->
                        _uiState.value = CartUiState.Error(exception.localizedMessage ?: "Unknown error occurred")
                    }
                )
            } catch (e: Exception) {
                _uiState.value = CartUiState.Error(e.localizedMessage ?: "Failed to connect to cart service")
            }
        }
    }
}
