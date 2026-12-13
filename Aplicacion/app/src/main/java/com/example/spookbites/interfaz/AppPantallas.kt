package com.example.spookbites.interfaz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spookbites.datos.AuthRepository
import com.example.spookbites.viewmodel.RelatosViewModel
import kotlinx.coroutines.launch

@Composable
fun AppPantallas(
    viewModel: RelatosViewModel = viewModel()
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    var cargando by remember { mutableStateOf(false) }
    var mensajeAuth by remember { mutableStateOf<String?>(null) }

    val destinoInicial = remember {
        if (AuthRepository.haySesion()) Rutas.PRINCIPAL else Rutas.AUTH
    }

    val entrada by navController.currentBackStackEntryAsState()
    val destino = entrada?.destination

    val enAreaPrincipal = destino?.hierarchy?.any { it.route == Rutas.PRINCIPAL } == true
    val esNivelSuperior = destino.esNivelSuperior()

    val titulo = when (destino?.route) {
        Rutas.MIS_RELATOS -> "Mis relatos"
        Rutas.COMUNIDAD -> "Comunidad"
        Rutas.ACERCA_DE -> "Acerca de"
        Rutas.DETALLE -> "Relato"
        else -> "Spookbites"
    }

    val email = AuthRepository.emailActual()
    val usuario = if (email != null) Usuario(nombre = email.substringBefore("@"), email = email) else null

    fun cerrarSesion() {
        scope.launch { drawerState.close() }
        AuthRepository.cerrarSesion()
        mensajeAuth = "Sesión cerrada"
        navController.navigate(Rutas.AUTH) {
            popUpTo(Rutas.PRINCIPAL) { inclusive = true }
        }
    }

    LaunchedEffect(mensajeAuth) {
        mensajeAuth?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            mensajeAuth = null
        }
    }

    LaunchedEffect(uiState.mensaje) {
        uiState.mensaje?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onMensajeMostrado()
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = esNivelSuperior,
        drawerContent = {
            ContenidoMenuLateral(
                usuario = usuario,
                destino = destino,
                onSeccionClick = { seccion ->
                    scope.launch { drawerState.close() }
                    navController.irASeccion(seccion.ruta)
                },
                onCerrarSesion = { cerrarSesion() }
            )
        }
    ) {
        Scaffold(
            topBar = {
                if (enAreaPrincipal) {
                    BarraSuperior(
                        titulo = titulo,
                        esNivelSuperior = esNivelSuperior,
                        onAbrirMenu = { scope.launch { drawerState.open() } },
                        onVolver = { navController.navigateUp() },
                        onEscribir = { viewModel.onAnadirClick() },
                        onRelatoAzar = {
                            if (uiState.relatosComunidad.isNotEmpty()) {
                                val relato = uiState.relatosComunidad.random()
                                navController.navigate(Rutas.detalle(relato.id, editable = false))
                            }
                        },
                        onAcercaDe = { navController.irASeccion(Rutas.ACERCA_DE) },
                        onCerrarSesion = { cerrarSesion() }
                    )
                }
            },
            bottomBar = {
                if (esNivelSuperior) {
                    BarraInferior(
                        destino = destino,
                        onSeccionClick = { seccion -> navController.irASeccion(seccion.ruta) }
                    )
                }
            },
            floatingActionButton = {
                if (destino?.route == Rutas.MIS_RELATOS) {
                    FloatingActionButton(
                        onClick = { viewModel.onAnadirClick() },
                        containerColor = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Escribir relato")
                    }
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = destinoInicial,
                modifier = Modifier.padding(innerPadding)
            ) {

                navigation(route = Rutas.AUTH, startDestination = Rutas.LOGIN) {

                    composable(Rutas.LOGIN) {
                        PantallaLogin(
                            cargando = cargando,
                            onEntrar = { email, password ->
                                cargando = true
                                AuthRepository.iniciarSesion(email, password) { error ->
                                    cargando = false
                                    if (error == null) {
                                        mensajeAuth = "Sesión iniciada"
                                        navController.navigate(Rutas.PRINCIPAL) {
                                            popUpTo(Rutas.AUTH) { inclusive = true }
                                        }
                                    } else {
                                        mensajeAuth = error
                                    }
                                }
                            },
                            onIrRegistro = { navController.navigate(Rutas.REGISTRO) },
                            onIrRecuperar = { navController.navigate(Rutas.RECUPERAR) }
                        )
                    }

                    composable(Rutas.REGISTRO) {
                        PantallaRegistro(
                            cargando = cargando,
                            onRegistrar = { email, password ->
                                cargando = true
                                AuthRepository.registrar(email, password) { error ->
                                    cargando = false
                                    if (error == null) {
                                        mensajeAuth = "Cuenta creada. ¡Bienvenido a Spookbites!"
                                        navController.navigate(Rutas.PRINCIPAL) {
                                            popUpTo(Rutas.AUTH) { inclusive = true }
                                        }
                                    } else {
                                        mensajeAuth = error
                                    }
                                }
                            },
                            onVolver = { navController.popBackStack() }
                        )
                    }

                    composable(Rutas.RECUPERAR) {
                        PantallaRecuperar(
                            cargando = cargando,
                            onEnviar = { email ->
                                cargando = true
                                AuthRepository.recuperarPassword(email) { error ->
                                    cargando = false
                                    if (error == null) {
                                        mensajeAuth = "Te hemos enviado un correo a $email"
                                        navController.popBackStack()
                                    } else {
                                        mensajeAuth = error
                                    }
                                }
                            },
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }

                navigation(route = Rutas.PRINCIPAL, startDestination = Rutas.INICIO) {

                    composable(Rutas.INICIO) {
                        PantallaInicio(
                            relatos = uiState.relatosComunidad,
                            onRelatoClick = { relato ->
                                navController.navigate(Rutas.detalle(relato.id, editable = false))
                            }
                        )
                    }

                    composable(Rutas.MIS_RELATOS) {
                        PantallaPrincipal(
                            relatos = uiState.relatos,
                            aviso = null,
                            onRelatoClick = { relato ->
                                navController.navigate(Rutas.detalle(relato.id, editable = true))
                            }
                        )
                    }

                    composable(Rutas.COMUNIDAD) {
                        PantallaPrincipal(
                            relatos = uiState.relatosComunidad,
                            aviso = "Relatos de la comunidad, iguales para todos los usuarios. Solo se pueden leer.",
                            onRelatoClick = { relato ->
                                navController.navigate(Rutas.detalle(relato.id, editable = false))
                            }
                        )
                    }

                    composable(Rutas.ACERCA_DE) {
                        PantallaAcercaDe()
                    }

                    composable(
                        route = Rutas.DETALLE,
                        arguments = listOf(
                            navArgument("relatoId") { type = NavType.StringType },
                            navArgument("editable") { type = NavType.BoolType }
                        )
                    ) { backStackEntry ->
                        val relatoId = backStackEntry.arguments?.getString("relatoId")
                        val editable = backStackEntry.arguments?.getBoolean("editable") ?: false
                        val relato = (uiState.relatos + uiState.relatosComunidad).find { it.id == relatoId }
                        if (relato != null) {
                            PantallaDetalle(
                                relato = relato,
                                editable = editable,
                                onEditar = { viewModel.onEditarClick(relato) },
                                onBorrar = { viewModel.onBorrarClick(relato) }
                            )
                        }
                    }
                }
            }

            BackHandler(enabled = drawerState.isOpen) {
                scope.launch { drawerState.close() }
            }
        }
    }

    uiState.relatoABorrar?.let { relato ->
        ConfirmarBorradoDialog(
            relato = relato,
            onCancelar = { viewModel.onCancelarBorrado() },
            onConfirmar = {
                viewModel.onConfirmarBorrado()
                navController.popBackStack()
            }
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