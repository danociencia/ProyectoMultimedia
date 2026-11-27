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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRecuperar(
    cargando: Boolean,
    snackbarHostState: SnackbarHostState,
    onEnviar: (String) -> Unit,
    onVolver: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorEmail = when {
        email.isBlank() -> "El correo es obligatorio"
        !email.contains("@") -> "El correo no es válido"
        else -> null
    }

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
            Text("Recuperar contraseña", fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold, fontSize = 30.sp)
            Text("Escribe tu correo y te enviaremos un enlace para cambiar la contraseña.")

            FormField(
                value = email,
                onValueChange = { email = it },
                label = "Correo electrónico",
                error = if (mostrarErrores) errorEmail else null
            )

            Button(
                onClick = {
                    if (errorEmail == null) {
                        onEnviar(email.trim())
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
                    Text("Enviar enlace")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaRecuperarPreview() {
    PantallaRecuperar(
        cargando = false,
        snackbarHostState = remember { SnackbarHostState() },
        onEnviar = {},
        onVolver = {}
    )
}