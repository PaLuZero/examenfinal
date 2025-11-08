package com.example.examenfinal.screens

import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.example.examenfinal.models.Usuario

@Composable
fun PerfilScreen(
    usuario: Usuario,
    onRegresar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Mi Perfil",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(20.dp))

        usuario.fotoBase64?.let {
            val bytes = Base64.decode(it, Base64.DEFAULT)
            val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = "Foto del usuario",
                modifier = Modifier
                    .size(150.dp)
                    .padding(8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Nombre: ${usuario.nombre}")
        Text("Edad: ${usuario.edad}")
        Text("Correo: ${usuario.email}")
        Text("No. Tarjeta: ${usuario.tarjeta}")
        Text("Rol: ${usuario.rol}")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onRegresar) {
            Text("Regresar")
        }
    }
}
