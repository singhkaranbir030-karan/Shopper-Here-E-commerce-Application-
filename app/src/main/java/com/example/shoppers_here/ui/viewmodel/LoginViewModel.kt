
package com.example.shoppers_here.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppers_here.data.model.LoginRequest
import com.example.shoppers_here.data.repository.ProductRepository
import com.example.shoppers_here.util.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<UIState<Unit>?>(null)
    val loginState: StateFlow<UIState<Unit>?> = _loginState.asStateFlow()

    fun login(username: String, password: String) {

        val usernameTrimmed = username.trim()
        val passwordTrimmed = password.trim()

        when {
            usernameTrimmed.isEmpty() -> {
                _loginState.value = UIState.Error("Username is required")
                return
            }

            usernameTrimmed.length < 3 -> {
                _loginState.value = UIState.Error("Username must contain minimum 3 characters")
                return
            }

            passwordTrimmed.isEmpty() -> {
                _loginState.value = UIState.Error("Password is required")
                return
            }

            passwordTrimmed.length < 6 -> {
                _loginState.value = UIState.Error("Password must contain minimum 6 characters")
                return
            }
        }

        viewModelScope.launch {

            try {

                _loginState.value = UIState.Loading

                repository.login(
                    LoginRequest(
                        username = usernameTrimmed,
                        password = passwordTrimmed
                    )
                ).onSuccess {

                    _loginState.value = UIState.Success(Unit)

                }.onFailure { throwable ->

                    val errorMessage = when (throwable) {

                        is HttpException -> {
                            when (throwable.code()) {
                                400 -> "Invalid username or password"
                                401 -> "Unauthorized user"
                                404 -> "API endpoint not found"
                                500 -> "Server error. Please try again later"
                                else -> "Something went wrong"
                            }
                        }

                        is IOException -> {
                            "No internet connection"
                        }

                        else -> {
                            throwable.message ?: "Login failed"
                        }
                    }

                    _loginState.value = UIState.Error(errorMessage)
                }

            } catch (e: Exception) {

                _loginState.value =
                    UIState.Error(e.message ?: "Unexpected error occurred")
            }
        }
    }

    fun resetState() {
        _loginState.value = null
    }
}
