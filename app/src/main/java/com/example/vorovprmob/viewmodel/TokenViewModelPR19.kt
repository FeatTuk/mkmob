package com.example.vorovprmob.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.vorovprmob.data.AuthRequest
import com.example.vorovprmob.data.TokenDataStore
import com.example.vorovprmob.service.RetrofitClient
import kotlinx.coroutines.launch
import retrofit2.HttpException

class TokenViewModelPR19(application: Application) : AndroidViewModel(application) {
    private val tokenStore = TokenDataStore(application)

    fun getOrCreateToken(
        identity: String,
        password: String,
        onTokenReady: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        if (identity.isBlank() || password.isBlank()) {
            onError("Заполните все поля")
            return
        }

        viewModelScope.launch {
            try {
                val authResponse = RetrofitClient.recipesAPI.auth(
                    AuthRequest(identity = identity, password = password)
                )

                val token = authResponse.token
                tokenStore.saveToken(token)

                Log.d("Token", "Успешная авторизация")
                onTokenReady(token)

            } catch (e: Exception) {
                Log.e("Token", "Ошибка авторизации: ${e.message}", e)

                if (e is HttpException) {
                    when (e.code()) {
                        400, 401 -> onError("Неверный email или пароль")
                        404 -> onError("Пользователь не найден")
                        else -> onError("Ошибка сервера: ${e.code()}")
                    }
                } else {
                    onError("Ошибка сети. Проверьте подключение")
                }
            }
        }
    }
}