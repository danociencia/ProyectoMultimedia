package com.example.spookbites.interfaz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(
    cargando: Boolean,
    snackbarHostState: SnackbarHostState,
    onRegistrar: (String, String) -> Unit,
    onVolver: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var repetir by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = when {
        email.isBlank() -> "El correo es obligatorio"
        !email.contains("@") -> "El correo no es válido"
        else -> null
    }
    val errorPassword = when {
        password.isBlank() -> "La contraseña es obligatoria"
        password.length < 6 -> "Mínimo 6 caracteres"
        else -> null
    }
    val errorRepetir = if (repetir != password) "Las contraseñas no coinciden" else null

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver al inicio de sesión")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Crear cuenta", fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 30.sp)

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
            OutlinedTextField(
                value = repetir,
                onValueChange = { repetir = it },
                label = { Text("Repetir contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                isError = mostrarErrores && errorRepetir != null,
                supportingText = if (mostrarErrores && errorRepetir != null) {
                    { Text(errorRepetir) }
                } else {
                    null
                },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (errorEmail == null && errorPassword == null && errorRepetir == null) {
                        onRegistrar(email.trim(), password)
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
                    Text("Registrarme")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaRegistroPreview() {
    PantallaRegistro(
        cargando = false,
        snackbarHostState = remember { SnackbarHostState() },
        onRegistrar = { _, _ -> },
        onVolver = {}
    )
}