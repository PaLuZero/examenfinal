package com.example.examenfinal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import com.example.examenfinal.models.Renta
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ReporteRentaScreen(
    onRegresar: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    var listaRentas by remember { mutableStateOf(listOf<Renta>()) }
    var mensaje by remember { mutableStateOf("Cargando rentas...") }

    // Leer rentas desde Firestore
    LaunchedEffect(Unit) {
        db.collection("rentas")
            .get()
            .addOnSuccessListener { docs ->
                val rentasTemp = mutableListOf<Renta>()
                for (doc in docs) {
                    val renta = Renta(
                        id = doc.id,
                        peliculaTitulo = doc.getString("peliculaTitulo") ?: "",
                        usuarioNombre = doc.getString("usuarioNombre") ?: "",
                        usuarioEmail = doc.getString("usuarioEmail") ?: "",
                        fecha = null
                    )
                    rentasTemp.add(renta)
                }
                listaRentas = rentasTemp
                mensaje = if (rentasTemp.isEmpty()) "No hay rentas registradas" else ""
            }
            .addOnFailureListener {
                mensaje = "Error al cargar rentas"
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Informe de Rentas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(listaRentas) { renta ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Película: ${renta.peliculaTitulo}")
                        Text("Usuario: ${renta.usuarioNombre}")
                        Text("Correo: ${renta.usuarioEmail}")

                        val fechaInicio = obtenerTextoFecha(renta.id, "fechaInicio")
                        val fechaFin = obtenerTextoFecha(renta.id, "fechaFin")

                        if (fechaInicio != null) Text("Fecha de inicio: $fechaInicio")
                        if (fechaFin != null) Text("Fecha de devolución: $fechaFin")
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

@Composable
fun obtenerTextoFecha(docId: String, campo: String): String? {
    val db = FirebaseFirestore.getInstance()
    var textoFecha by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(docId, campo) {
        db.collection("rentas").document(docId).get()
            .addOnSuccessListener { documento ->
                val ts = documento.getTimestamp(campo)
                if (ts != null) {
                    val fecha = ts.toDate()
                    val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    
                    formato.timeZone = java.util.TimeZone.getTimeZone("America/Guatemala")

                    textoFecha = formato.format(fecha)
                }
            }
    }

    return textoFecha
}


