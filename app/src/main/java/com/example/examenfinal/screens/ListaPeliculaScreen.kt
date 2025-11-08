package com.example.examenfinal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.example.examenfinal.models.Pelicula
import com.example.examenfinal.models.Usuario
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun ListaPeliculaScreen(
    usuario: Usuario,
    onRegresar: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val peliculas = listOf(
        Pelicula("1", "El viaje de Chihiro", "Animación / Fantasía", 2001),
        Pelicula("2", "Your Name", "Anime / Romance", 2016),
        Pelicula("3", "Avengers: Endgame", "Acción / Superhéroes", 2019),
        Pelicula("4", "Shrek 2", "Animación / Comedia", 2004),
        Pelicula("5", "Jurassic World", "Aventura / Ciencia ficción", 2015),
        Pelicula("6", "One Piece Film: Red", "Anime / Aventura", 2022)
    )

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Lista de Películas",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(peliculas) { pelicula ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = pelicula.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(text = "Categoría: ${pelicula.descripcion}")

                            Spacer(modifier = Modifier.height(8.dp))

                            Button(
                                onClick = {
                                    val fechaInicio = Timestamp.now()
                                    val calendar = Calendar.getInstance()
                                    calendar.add(Calendar.DAY_OF_YEAR, 3)
                                    val fechaFin = Timestamp(calendar.time)

                                    val renta = hashMapOf(
                                        "peliculaTitulo" to pelicula.titulo,
                                        "usuarioNombre" to usuario.nombre,
                                        "usuarioEmail" to usuario.email,
                                        "fechaInicio" to fechaInicio,
                                        "fechaFin" to fechaFin
                                    )

                                    db.collection("rentas")
                                        .add(renta)
                                        .addOnSuccessListener {
                                            scope.launch {
                                                snackbarHostState.showSnackbar("Película rentada correctamente")
                                            }
                                        }
                                        .addOnFailureListener {
                                            scope.launch {
                                                snackbarHostState.showSnackbar("Error al registrar la renta")
                                            }
                                        }
                                }
                            ) {
                                Text("Rentar")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onRegresar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Regresar")
            }
        }
    }
}


