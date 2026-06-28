package com.visualstudioex3.login2.viewmodels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class LoginViewModel : ViewModel() {
    var usuario: String by mutableStateOf("")
        private set

    var password: String by mutableStateOf("")
        private set

    var mensaje: String by mutableStateOf("")
        private set

    var cargando by mutableStateOf(false)
        private set

    fun onUsuarioChange(text: String) {
        usuario = text
    }

    fun onPasswordChange(text: String) {
        password = text
    }

    fun login(conectado: Boolean) {
        viewModelScope.launch {
            cargando = true
            mensaje = "Iniciando sesión..."

            delay(3000.milliseconds)

            mensaje = if (conectado) {
                if (usuario == "admin" && password == "1234") {
                    "Login correcto"
                } else {
                    "Usuario o contraseña incorrectos"
                }
            } else {
                "No hay conexión a Internet"
            }

            cargando = false
        }
    }
}
