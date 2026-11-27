package com.example.spookbites.interfaz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaLogin(
    cargando: Boolean,
    snackbarHostState: SnackbarHostState,
    onEntrar: (String, String) -> Unit,
    onIrRegistro: () -> Unit,
    onIrRecuperar: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = when {
        email.isBlank() -> "El correo es obligatorio"
        !email.contains("@") -> "El correo no es válido"
        else -> null
    }
    val errorPassword = if (password.isBlank()) "La contraseña es obligatoria" else null

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Spookbites", fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 36.sp)
            Text("Inicia sesión para leer y escribir relatos")

            FormField(
                value = email,
                onValueChange = { email = it },
                label = "Correo electrónico",
                error = if (mostrarErrores) errorEmail else null
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                isError = mostrarErrores && errorPassword != null,
                supportingText = if (mostrarErrores && errorPassword != null) {
                    { Text(errorPassword) }
                } else {
                    null
                },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (errorEmail == null && errorPassword == null) {
                        onEntrar(email.trim(), password)
                    } else {
                        mostrarErrores = true
                    }
                },
                enabled = !cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (cargando) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = MaterialTheme.colorScheme.background)
                } else {
                    Text("Entrar")
                }
            }

            TextButton(onClick = onIrRecuperar) { Text("¿Has olvidado tu contraseña?") }
            TextButton(onClick = onIrRegistro) { Text("¿No tienes cuenta? Regístrate") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLoginPreview() {
    PantallaLogin(
        cargando = false,
        snackbarHostState = remember { SnackbarHostState() },
        onEntrar = { _, _ -> },
        onIrRegistro = {},
        onIrRecuperar = {}
    )
}