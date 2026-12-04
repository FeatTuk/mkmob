package com.example.vorovprmob

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.vorovprmob.ui.elems.AuthButton // <-- Импорт новой кнопки
import com.example.vorovprmob.ui.elems.AuthHeader
import com.example.vorovprmob.ui.elems.AuthTextField

@Composable
fun AuthScreen(
    onLoginClick: (String, String) -> Unit
) {
    var email by remember { mutableStateOf("featytuk@mail.com") }
    var password by remember { mutableStateOf("123456780") }

    val isFormValid = email.isNotBlank() && password.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        AuthHeader()
        Spacer(modifier = Modifier.height(48.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Hello !",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF909090),
                fontWeight = FontWeight.Normal
            )
            Text(
                text = "WELCOME BACK",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF303030),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        AuthTextField(label = "Email", value = email, onValueChange = { email = it })
        Spacer(modifier = Modifier.height(16.dp))
        AuthTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            isPassword = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        AuthButton(
            text = "Log in",
            enabled = isFormValid,
            onClick = { onLoginClick(email, password) }
        )
    }
}