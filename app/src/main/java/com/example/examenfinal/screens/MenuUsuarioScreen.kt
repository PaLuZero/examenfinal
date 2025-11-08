package com.example.examenfinal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuUsuarioScreen(
    onPerfil: () -> Unit,
    onPeliculas: () -> Unit,
    onSalir: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Menú de Usuario", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onPerfil, modifier = Modifier.fillMaxWidth()) {
            Text("Ver Perfil")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onPeliculas, modifier = Modifier.fillMaxWidth()) {
            Text("Lista de Películas")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onSalir,
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}

