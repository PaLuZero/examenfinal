package com.example.examenfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.examenfinal.models.Usuario
import com.example.examenfinal.screens.*
import com.example.examenfinal.ui.theme.ExamenfinalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExamenfinalTheme {
                AppNavegacion()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion() {
    var pantalla by remember { mutableStateOf("login") }
    var usuario by remember { mutableStateOf<Usuario?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = when (pantalla) {
                            "login" -> "Renta Virtual de Películas"
                            "registro" -> "Registro"
                            "menuUsuario" -> "Menú Usuario"
                            "menuAdmin" -> "Menú Administrador"
                            "perfil" -> "Perfil de Usuario"
                            "peliculas" -> "Lista de Películas"
                            "rentas" -> "Informe de Rentas"
                            else -> "Renta Virtual"
                        }
                    )
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {

            when (pantalla) {

                "login" -> LoginScreen(
                    onIrRegistro = { pantalla = "registro" },
                    onLoginExitoso = {
                        usuario = it
                        pantalla = if (it.rol == "administrador") "menuAdmin" else "menuUsuario"
                    }
                )

                "registro" -> RegistroScreen(
                    onRegistroExitoso = {
                        usuario = it
                        pantalla = if (it.rol == "administrador") "menuAdmin" else "menuUsuario"
                    },
                    onCancelar = { pantalla = "login" }
                )

                "menuUsuario" -> MenuUsuarioScreen(
                    onPerfil = { pantalla = "perfil" },
                    onPeliculas = { pantalla = "peliculas" },
                    onSalir = {
                        usuario = null
                        pantalla = "login"
                    }
                )

                "menuAdmin" -> usuario?.let {
                    MenuAdminScreen(
                        usuario = it,
                        onVerPerfil = { pantalla = "perfil" },
                        onVerRentas = { pantalla = "rentas" },
                        onCerrarSesion = {
                            usuario = null
                            pantalla = "login"
                        }
                    )
                }

                "perfil" -> usuario?.let {
                    PerfilScreen(
                        usuario = it,
                        onRegresar = {
                            pantalla = if (it.rol == "administrador") "menuAdmin" else "menuUsuario"
                        }
                    )
                }

                "peliculas" -> usuario?.let {
                    ListaPeliculaScreen(it) { pantalla = "menuUsuario" }
                }

                "rentas" -> ReporteRentaScreen { pantalla = "menuAdmin" }
            }
        }
    }
}









