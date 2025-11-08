package com.example.examenfinal.screens

import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import java.io.InputStream
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.examenfinal.models.Usuario

@Composable
fun RegistroScreen(
    onRegistroExitoso: (Usuario) -> Unit,
    onCancelar: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var tarjeta by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("cliente") }
    var fotoBase64 by remember { mutableStateOf<String?>(null) }
    var mensaje by remember { mutableStateOf("") }

    // Selector de imagen
    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            val input: InputStream? = context.contentResolver.openInputStream(uri)
            val bytes = input?.readBytes()
            fotoBase64 = Base64.encodeToString(bytes, Base64.DEFAULT)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Registro de Usuario", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre completo") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = edad, onValueChange = { edad = it }, label = { Text("Edad") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = tarjeta, onValueChange = { tarjeta = it }, label = { Text("No. Tarjeta de crédito") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Correo electrónico") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Contraseña") })
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text("Rol:")
            Spacer(modifier = Modifier.width(10.dp))
            DropdownMenuButton(selectedRole = rol, onRoleSelected = { rol = it })
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { imagePicker.launch("image/*") }) {
            Text("Seleccionar foto")
        }

        Spacer(modifier = Modifier.height(8.dp))

        fotoBase64?.let {
            val bytes = Base64.decode(it, Base64.DEFAULT)
            val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            Image(bitmap = bmp.asImageBitmap(), contentDescription = "Foto seleccionada", modifier = Modifier.size(120.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            if (nombre.isBlank() || email.isBlank() || password.isBlank()) {
                mensaje = "Complete los campos obligatorios"
            } else {
                val nuevoUsuario = hashMapOf(
                    "nombre" to nombre,
                    "edad" to edad,
                    "tarjeta" to tarjeta,
                    "email" to email,
                    "password" to password,
                    "rol" to rol,
                    "fotoBase64" to fotoBase64
                )
                db.collection("usuarios")
                    .add(nuevoUsuario)
                    .addOnSuccessListener {
                        mensaje = "Registro exitoso"
                        onRegistroExitoso(
                            Usuario(
                                id = it.id,
                                nombre = nombre,
                                edad = edad,
                                tarjeta = tarjeta,
                                email = email,
                                password = password,
                                rol = rol,
                                fotoBase64 = fotoBase64
                            )
                        )
                    }
                    .addOnFailureListener {
                        mensaje = "Error al registrar usuario"
                    }
            }
        }) {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = onCancelar) {
            Text("Cancelar")
        }

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(mensaje)
        }
    }
}

@Composable
fun DropdownMenuButton(selectedRole: String, onRoleSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Button(onClick = { expanded = true }) {
            Text(selectedRole)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text("cliente") }, onClick = {
                onRoleSelected("cliente")
                expanded = false
            })
            DropdownMenuItem(text = { Text("administrador") }, onClick = {
                onRoleSelected("administrador")
                expanded = false
            })
        }
    }
}
