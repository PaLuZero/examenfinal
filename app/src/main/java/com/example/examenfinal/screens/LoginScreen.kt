package com.example.examenfinal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import com.example.examenfinal.models.Usuario

@Composable
fun LoginScreen(
    onIrRegistro: () -> Unit,
    onLoginExitoso: (Usuario) -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Iniciar Sesión", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            if (email.isBlank() || password.isBlank()) {
                mensaje = "Complete los campos"
            } else {
                db.collection("usuarios")
                    .whereEqualTo("email", email)
                    .whereEqualTo("password", password)
                    .get()
                    .addOnSuccessListener { docs ->
                        if (!docs.isEmpty) {
                            val doc = docs.first()
                            val usuario = Usuario(
                                id = doc.id,
                                nombre = doc.getString("nombre") ?: "",
                                edad = doc.getString("edad") ?: "",
                                tarjeta = doc.getString("tarjeta") ?: "",
                                email = doc.getString("email") ?: "",
                                password = doc.getString("password") ?: "",
                                rol = doc.getString("rol") ?: "cliente",
                                fotoBase64 = doc.getString("fotoBase64")
                            )
                            mensaje = "Inicio de sesión exitoso"
                            onLoginExitoso(usuario)
                        } else {
                            mensaje = "Usuario o contraseña incorrectos"
                        }
                    }
                    .addOnFailureListener {
                        mensaje = "Error al conectar con Firestore"
                    }
            }
        }) {
            Text("Ingresar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = onIrRegistro) {
            Text("¿No tienes cuenta? Regístrate aquí")
        }

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(mensaje)
        }
    }
}
