package com.example.spookbites.interfaz

import androidx.activity.compose.BackHandler
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spookbites.datos.AuthRepository
import com.example.spookbites.viewmodel.RelatosViewModel

@Composable
fun AppPantallas(
    viewModel: RelatosViewModel = viewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    var conSesion by rememberSaveable { mutableStateOf(AuthRepository.haySesion()) }
    var pantallaAcceso by rememberSaveable { mutableStateOf("login") }
    var cargando by remember { mutableStateOf(false) }
    var mensajeAuth by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(mensajeAuth) {
        mensajeAuth?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            mensajeAuth = null
        }
    }

    if (!conSesion) {
        BackHandler(enabled = pantallaAcceso != "login") {
            pantallaAcceso = "login"
        }

        when (pantallaAcceso) {
            "registro" -> PantallaRegistro(
                cargando = cargando,
                snackbarHostState = snackbarHostState,
                onRegistrar = { email, password ->
                    cargando = true
                    AuthRepository.registrar(email, password) { error ->
                        cargando = false
                        if (error == null) {
                            conSesion = true
                            mensajeAuth = "Cuenta creada. ¡Bienvenido a Spookbites!"
                        } else {
                            mensajeAuth = error
                        }
                    }
                },
                onVolver = { pantallaAcceso = "login" }
            )
            "recuperar" -> PantallaRecuperar(
                cargando = cargando,
                snackbarHostState = snackbarHostState,
                onEnviar = { email ->
                    cargando = true
                    AuthRepository.recuperarPassword(email) { error ->
                        cargando = false
                        if (error == null) {
                            pantallaAcceso = "login"
                            mensajeAuth = "Te hemos enviado un correo a $email"
                        } else {
                            mensajeAuth = error
                        }
                    }
                },
                onVolver = { pantallaAcceso = "login" }
            )
            else -> PantallaLogin(
                cargando = cargando,
                snackbarHostState = snackbarHostState,
                onEntrar = { email, password ->
                    cargando = true
                    AuthRepository.iniciarSesion(email, password) { error ->
                        cargando = false
                        if (error == null) {
                            conSesion = true
                            mensajeAuth = "Sesión iniciada"
                        } else {
                            mensajeAuth = error
                        }
                    }
                },
                onIrRegistro = { pantallaAcceso = "registro" },
                onIrRecuperar = { pantallaAcceso = "recuperar" }
            )
        }
    } else {
        val relatoSeleccionado = uiState.relatos.find { it.id == uiState.idSeleccionado }

        BackHandler(enabled = relatoSeleccionado != null) {
            viewModel.onVolver()
        }

        LaunchedEffect(uiState.mensaje) {
            uiState.mensaje?.let { mensaje ->
                snackbarHostState.showSnackbar(mensaje)
                viewModel.onMensajeMostrado()
            }
        }

        if (relatoSeleccionado == null) {
            PantallaPrincipal(
                relatos = uiState.relatos,
                snackbarHostState = snackbarHostState,
                onRelatoClick = { relato -> viewModel.onRelatoClick(relato) },
                onAnadirClick = { viewModel.onAnadirClick() },
                onCerrarSesion = {
                    AuthRepository.cerrarSesion()
                    conSesion = false
                    pantallaAcceso = "login"
                    mensajeAuth = "Sesión cerrada"
                }
            )
        } else {
            PantallaDetalle(
                relato = relatoSeleccionado,
                snackbarHostState = snackbarHostState,
                onVolver = { viewModel.onVolver() },
                onEditar = { viewModel.onEditarClick(relatoSeleccionado) },
                onBorrar = { viewModel.onBorrarClick(relatoSeleccionado) }
            )
        }

        uiState.relatoABorrar?.let { relato ->
            ConfirmarBorradoDialog(
                relato = relato,
                onCancelar = { viewModel.onCancelarBorrado() },
                onConfirmar = { viewModel.onConfirmarBorrado() }
            )
        }

        if (uiState.dialogoAltaAbierto) {
            RelatoDialog(
                onCancelar = { viewModel.onCerrarDialogoAlta() },
                onGuardar = { titulo, autor, tipo, texto ->
                    viewModel.onGuardarNuevo(titulo, autor, tipo, texto)
                }
            )
        }

        uiState.relatoAEditar?.let { relato ->
            RelatoDialog(
                relatoAEditar = relato,
                onCancelar = { viewModel.onCerrarDialogoEdicion() },
                onGuardar = { titulo, autor, tipo, texto ->
                    viewModel.onGuardarEdicion(relato.id, titulo, autor, tipo, texto)
                }
            )
        }
    }
}